package com.sofka.erplite.infrastructure.api.controller.command;

import com.sofka.erplite.application.commands.product.CreateProductCommandRequest;
import com.sofka.erplite.application.commands.product.DesactiveCommandRequest;
import com.sofka.erplite.application.commands.product.UpdateStockCommandRequest;
import com.sofka.erplite.domain.interfaces.IMediator;
import com.sofka.erplite.domain.shared.response.BaseResponse;
import com.sofka.erplite.infrastructure.api.shared.paths.ApiPaths;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping(path = ApiPaths.COMMANDS_PRODUCTS)
@RequiredArgsConstructor
@Tag(name = "Command Products", description = "Endpoints de comandos para gestión de productos")
public class CommandProductController {
    private final IMediator mediator;

    @Operation(summary = "Crear producto", description = "Crea un nuevo producto en el sistema")
    @ApiResponse(responseCode = "201", description = "Producto creado exitosamente")
    @ApiResponse(responseCode = "400", description = "Datos de producto inválidos")
    @ApiResponse(responseCode = "409", description = "Violación de regla de negocio")
    @ApiResponse(responseCode = "422", description = "Error al procesar el comando")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @PostMapping
    public ResponseEntity<BaseResponse<String>> createProduct(@Valid @RequestBody CreateProductCommandRequest request) {
        var response = mediator.send(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(BaseResponse.of(response));
    }




    @Operation(summary = "Desactivar producto", description = "Desactiva un producto activo")
    @ApiResponse(responseCode = "200", description = "Producto desactivado exitosamente")
    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    @ApiResponse(responseCode = "409", description = "Violación de regla de negocio")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @PatchMapping("/{productId}/deactivate")
    public ResponseEntity<Void> deactivateProduct(@PathVariable String productId) {
        var command = DesactiveCommandRequest.builder()
                .productId(productId)
                .build();

        mediator.send(command);

        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Cambiar stock de producto", description = "Cambia el stock de un producto")
    @ApiResponse(responseCode = "200", description = "Stock actualizado exitosamente")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    @ApiResponse(responseCode = "409", description = "Violación de regla de negocio")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @PatchMapping("/stock")
    public ResponseEntity<Void> changeStock(@Valid @RequestBody UpdateStockCommandRequest request) {
        mediator.send(request);
        return ResponseEntity.ok().build();
    }
}
