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
public class CancelOrderCommandHandler implements ICommandHandler<CancelOrderCommandRequest, Void> {
    private final OrderRepositoryPort orderRepository;

    @Override
    public Void handle(CancelOrderCommandRequest command) {

        Order order = findByIdOrder(command.orderId());
        order.cancel(command.reason());
        orderRepository.save(order);
        return null;
    }

    @Override
    public Class<CancelOrderCommandRequest> getCommandType() {
        return CancelOrderCommandRequest.class;
    }

    private Order findByIdOrder(String orderId) {
        OrderId orderIdVo = OrderId.of(UUID.fromString(orderId));
        return orderRepository.findById(orderIdVo.value())
                .orElseThrow(() -> new OrderNotFoundException("Order not found: " + orderId));
    }
}
