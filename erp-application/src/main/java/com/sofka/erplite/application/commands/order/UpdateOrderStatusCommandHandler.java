package com.sofka.erplite.application.commands.order;

import com.sofka.erplite.domain.interfaces.ICommandHandler;
import com.sofka.erplite.domain.models.order.Order;
import com.sofka.erplite.domain.models.order.ports.out.OrderRepositoryPort;
import com.sofka.erplite.domain.models.order.vo.OrderId;
import com.sofka.erplite.domain.shared.exception.OrderNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class UpdateOrderStatusCommandHandler implements ICommandHandler<UpdateOrderStatusCommandRequest, Void> {

    private final OrderRepositoryPort orderRepository;

    @Override
    public Void handle(UpdateOrderStatusCommandRequest request) {
        Order order = findByIdOrder(request.orderId());

        switch (request.newStatus()) {
            case "CONFIRMED" -> order.confirm();
            case "SHIPPED" -> order.ship();
            case "DELIVERED" -> order.deliver();
            default -> throw new IllegalArgumentException("Invalid status: " + request.newStatus());
        }

        orderRepository.save(order);
        return null;
    }

    @Override
    public Class<UpdateOrderStatusCommandRequest> getCommandType() {
        return UpdateOrderStatusCommandRequest.class;
    }

    private Order findByIdOrder(String orderId) {
        OrderId orderIdVo = OrderId.of(UUID.fromString(orderId));
        return orderRepository.findById(orderIdVo.value())
                .orElseThrow(() -> new OrderNotFoundException("Order not found: " + orderId));
    }

}
