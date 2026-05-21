package com.sofka.erplite.api.controller.queries;

import com.sofka.erplite.api.shared.paths.ApiPaths;
import com.sofka.erplite.application.queries.product.FindProductActiveQuery;
import com.sofka.erplite.application.queries.product.FindProductByCategory;
import com.sofka.erplite.application.queries.product.FindProductByIdQuery;
import com.sofka.erplite.application.queries.product.FindProductBySkuQuery;
import com.sofka.erplite.application.queries.product.FindProductByTextQuery;
import com.sofka.erplite.application.queries.product.records.FindProductActiveQueryRecord;
import com.sofka.erplite.application.queries.product.records.FindProductByCategoryQueryRecord;
import com.sofka.erplite.application.queries.product.records.FindProductByIdQueryRecord;
import com.sofka.erplite.application.queries.product.records.FindProductBySkuQueryRecord;
import com.sofka.erplite.application.queries.product.records.FindProductByTextQueryRecord;
import com.sofka.erplite.domain.interfaces.IMediator;
import com.sofka.erplite.domain.shared.response.BaseResponse;
import com.sofka.erplite.domain.views.ProductView;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping(path = ApiPaths.QUERIES_PRODUCTS)
@RequiredArgsConstructor
@Tag(name = "Query Products", description = "Endpoints de consulta para productos")
public class QueryProductController {
    private final IMediator mediator;

    @Operation(summary = "Obtener productos activos", description = "Retorna todos los productos activos")
    @ApiResponse(responseCode = "200", description = "Lista de productos activos")
    @GetMapping(path = "/active")
    public ResponseEntity<BaseResponse<List<ProductView>>> getActiveProducts() {
        log.info("GET active products");
        var query = new FindProductActiveQueryRecord();
        var response = mediator.query(query);
        return ResponseEntity.ok(BaseResponse.of(response));
    }

    @Operation(summary = "Buscar productos por texto", description = "Busca productos cuyo nombre o descripción contenga el texto indicado")
    @ApiResponse(responseCode = "200", description = "Lista de productos encontrados")
    @GetMapping(path = "/search")
    public ResponseEntity<BaseResponse<List<ProductView>>> searchProducts(
            @Parameter(description = "Texto a buscar", required = true)
            @RequestParam String text) {
        log.info("GET products by text: {}", text);
        var query = new FindProductByTextQueryRecord(text);
        var response = mediator.query(query);
        return ResponseEntity.ok(BaseResponse.of(response));
    }

    @Operation(summary = "Obtener producto por ID", description = "Retorna el producto correspondiente al ID indicado")
    @ApiResponse(responseCode = "200", description = "Producto encontrado")
    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    @GetMapping(path = "/{id}")
    public ResponseEntity<BaseResponse<ProductView>> getProductById(
            @Parameter(description = "ID del producto", required = true)
            @PathVariable String id) {
        log.info("GET product by id: {}", id);
        var query = new FindProductByIdQueryRecord(id);
        var response = mediator.query(query);
        return ResponseEntity.ok(BaseResponse.of(response));
    }

    @Operation(summary = "Obtener producto por SKU", description = "Retorna el producto correspondiente al SKU indicado")
    @ApiResponse(responseCode = "200", description = "Producto encontrado")
    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    @GetMapping(path = "/sku/{sku}")
    public ResponseEntity<BaseResponse<ProductView>> getProductBySku(
            @Parameter(description = "SKU del producto", required = true)
            @PathVariable String sku) {
        log.info("GET product by sku: {}", sku);
        var query = new FindProductBySkuQueryRecord(sku);
        var response = mediator.query(query);
        return ResponseEntity.ok(BaseResponse.of(response));
    }

    @Operation(summary = "Obtener productos por categoría", description = "Retorna todos los productos de la categoría indicada")
    @ApiResponse(responseCode = "200", description = "Lista de productos de la categoría")
    @GetMapping(path = "/category/{category}")
    public ResponseEntity<BaseResponse<List<ProductView>>> getProductsByCategory(
            @Parameter(description = "Categoría del producto", required = true)
            @PathVariable String category) {
        log.info("GET products by category: {}", category);
        var query = new FindProductByCategoryQueryRecord(category);
        var response = mediator.query(query);
        return ResponseEntity.ok(BaseResponse.of(response));
    }
}
