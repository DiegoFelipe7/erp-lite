package com.sofka.erplite.infrastructure.api.controller.command;

import com.sofka.erplite.application.commands.order.CancelOrderCommandRequest;
import com.sofka.erplite.application.commands.order.CreateOrderCommandRequest;
import com.sofka.erplite.application.commands.order.UpdateOrderStatusCommandRequest;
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

import java.net.URI;

@Slf4j
@RestController
@RequestMapping(path = ApiPaths.COMMANDS_ORDERS)
@RequiredArgsConstructor
@Tag(name = "Command Orders", description = "Endpoints de comandos para gestión de órdenes")
public class CommandOrderController {
    private final IMediator mediator;

    @Operation(summary = "Crear orden", description = "Crea una nueva orden de compra en el sistema")
    @ApiResponse(responseCode = "201", description = "Orden creada exitosamente")
    @ApiResponse(responseCode = "400", description = "Datos de orden inválidos")
    @ApiResponse(responseCode = "409", description = "Violación de regla de negocio")
    @ApiResponse(responseCode = "422", description = "Error al procesar el comando")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @PostMapping
    public ResponseEntity<BaseResponse<String>> createOrder(@Valid @RequestBody CreateOrderCommandRequest createOrderCommandRequest) {
        log.info("[Controller] POST /orders - Creating order for customerId={}", createOrderCommandRequest.customerId());
        var orderId = mediator.send(createOrderCommandRequest);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(BaseResponse.of(URI.create(ApiPaths.COMMANDS_ORDERS + "/" + orderId).toString()));

    }

    @Operation(summary = "Cancelar orden", description = "Cancela una orden existente indicando el motivo de la cancelación")
    @ApiResponse(responseCode = "204", description = "Orden cancelada exitosamente")
    @ApiResponse(responseCode = "409", description = "Violación de regla de negocio")
    @ApiResponse(responseCode = "422", description = "Error al procesar el comando")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @PatchMapping(path = "/{id}/cancel")
    public ResponseEntity<Void> cancelOrder(@PathVariable("id") String orderId, @RequestParam("reason") String reason) {
        log.info("[Controller] PATCH /orders/{id}/cancel - Cancelling order with id={}", orderId);
        var command = CancelOrderCommandRequest.builder()
                .orderId(orderId)
                .reason(reason)
                .build();

        mediator.send(command);

        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Actualizar estado de orden", description = "Actualiza el estado de una orden existente a CONFIRMADA, ENVIADA o ENTREGADA")
    @ApiResponse(responseCode = "204", description = "Estado de orden actualizado exitosamente")
    @ApiResponse(responseCode = "400", description = "Estado inválido")
    @ApiResponse(responseCode = "409", description = "Violación de regla de negocio")
    @ApiResponse(responseCode = "422", description = "Error al procesar el comando  ")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @PatchMapping(path = "/{id}/status")
    public ResponseEntity<Void> updateOrderStatus(@PathVariable("id") String orderId, @RequestParam("status") String newStatus) {
        log.info("[Controller] PATCH /orders/{id}/status - Updating order status with id={} to {}", orderId, newStatus);
        var command = UpdateOrderStatusCommandRequest.builder()
                .orderId(orderId)
                .newStatus(newStatus)
                .build();

        mediator.send(command);

        return ResponseEntity.noContent().build();
    }


}
