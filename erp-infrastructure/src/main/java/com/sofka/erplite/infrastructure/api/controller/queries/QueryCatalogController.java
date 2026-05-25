package com.sofka.erplite.infrastructure.api.controller.queries;

import com.sofka.erplite.application.queries.catalog.records.FindCatalogByIdTypeQueryRecord;
import com.sofka.erplite.application.queries.catalog.records.FindCatalogItemByCodeQueryRecord;
import com.sofka.erplite.application.queries.catalog.records.FindCatalogItemsByTypeQueryRecord;
import com.sofka.erplite.domain.interfaces.IMediator;
import com.sofka.erplite.domain.shared.response.BaseResponse;
import com.sofka.erplite.domain.views.CatalogView;
import com.sofka.erplite.domain.views.ItemsView;
import com.sofka.erplite.infrastructure.api.shared.paths.ApiPaths;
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
@RequestMapping(path = ApiPaths.QUERIES_CATALOGS)
@RequiredArgsConstructor
@Tag(name = "Query Catalogs", description = "Endpoints de consulta para catálogos e ítems")
public class QueryCatalogController {
    private final IMediator mediator;

    @Operation(summary = "Obtener catálogo por tipo", description = "Retorna el catálogo correspondiente al tipo indicado")
    @ApiResponse(responseCode = "200", description = "Catálogo encontrado")
    @ApiResponse(responseCode = "404", description = "Catálogo no encontrado")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @GetMapping(path = "/{type}")
    public ResponseEntity<BaseResponse<CatalogView>> getByType(
            @Parameter(name = "type", description = "Tipo de catálogo (ej. CATEGORY, CURRENCY)", required = true, example = "CATEGORY")
            @PathVariable("type") String type) {
        log.info("GET catalog by type: {}", type);

        var query = FindCatalogByIdTypeQueryRecord.builder()
                .type(type)
                .build();

        var response = mediator.query(query);

        return ResponseEntity.ok(BaseResponse.of(response));
    }

    @Operation(summary = "Obtener ítems de un catálogo por tipo", description = "Retorna todos los ítems del catálogo del tipo especificado")
    @ApiResponse(responseCode = "200", description = "Lista de ítems del catálogo")
    @GetMapping(path = "/{type}/items")
    public ResponseEntity<BaseResponse<List<ItemsView>>> getItemsByType(
            @Parameter(name = "type", description = "Tipo de catálogo (ej. CATEGORY, CURRENCY)", required = true, example = "CATEGORY")
            @PathVariable("type") String type) {
        log.info("GET catalog items by type: {}", type);

        var query = FindCatalogItemsByTypeQueryRecord.builder()
                .type(type)
                .build();

        var response = mediator.query(query);

        return ResponseEntity.ok(BaseResponse.of(response));
    }

    @Operation(summary = "Obtener ítem de catálogo por tipo y código", description = "Retorna un ítem específico del catálogo filtrando por tipo y código")
    @ApiResponse(responseCode = "200", description = "Ítem encontrado")
    @ApiResponse(responseCode = "404", description = "Ítem no encontrado")
    @GetMapping(path = "/{type}/items", params = "code")
    public ResponseEntity<BaseResponse<ItemsView>> getItemByTypeAndCode(
            @Parameter(name = "type", description = "Tipo de catálogo (ej. CATEGORY, CURRENCY)", required = true, example = "CATEGORY")
            @PathVariable("type") String type,
            @Parameter(name = "code", description = "Código del ítem dentro del catálogo", required = true, example = "ELECTRONICS")
            @RequestParam("code") String code) {
        log.info("GET catalog item by type: {} and code: {}", type, code);

        var query = FindCatalogItemByCodeQueryRecord.builder()
                .type(type)
                .code(code)
                .build();

        var response = mediator.query(query);

        return ResponseEntity.ok(BaseResponse.of(response));
    }
}
