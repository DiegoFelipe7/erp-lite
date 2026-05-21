package com.sofka.erplite.application.commands.order;

import com.sofka.erplite.domain.interfaces.ICommandHandler;
import com.sofka.erplite.domain.models.customer.CustomerInfo;
import com.sofka.erplite.domain.models.customer.port.out.CustomerGatewayPort;
import com.sofka.erplite.domain.models.order.Order;
import com.sofka.erplite.domain.models.order.OrderItem;
import com.sofka.erplite.domain.models.order.ports.out.OrderRepositoryPort;
import com.sofka.erplite.domain.models.order.vo.Customer;
import com.sofka.erplite.domain.models.order.vo.OrderNumber;
import com.sofka.erplite.domain.models.product.Product;
import com.sofka.erplite.domain.models.product.ports.out.ProductRepositoryPort;
import com.sofka.erplite.domain.models.product.vo.ProductId;
import com.sofka.erplite.domain.shared.exception.ClientNotFoundException;
import com.sofka.erplite.domain.shared.exception.ProductNotFoundException;
import com.sofka.erplite.domain.shared.vo.CustomerId;
import com.sofka.erplite.domain.shared.vo.Quantity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;
@Component
@RequiredArgsConstructor
@Slf4j
public class CreateOrderCommandHandler implements ICommandHandler<CreateOrderCommandRequest, String> {
    private final CustomerGatewayPort customerGateway;
    private final OrderRepositoryPort orderRepository;
    private final ProductRepositoryPort productRepository;

    @Override
    public String handle(CreateOrderCommandRequest command) {
        Customer customer = findByIdCustomer(command.customerId());
        List<OrderItem> orderItems = createOrderItems(command.items());
        OrderNumber orderNumber = generateOrderNumber();
        Order orderRoot = Order.create(
                orderNumber,
                customer,
                orderItems,
                command.createdBy()
        );
        Order order = this.orderRepository.save(orderRoot);
        return order.getId().toString();
    }

    @Override
    public Class<CreateOrderCommandRequest> getCommandType() {
        return CreateOrderCommandRequest.class;
    }

    private Customer findByIdCustomer(Long customerId) {
        CustomerInfo customer = customerGateway.findById(customerId)
                .orElseThrow(() -> new ClientNotFoundException("Customer not found: " + customerId));

        CustomerId customerIdVo = CustomerId.of(customer.id());

        return Customer.of(customerIdVo, customer.name());
    }

    private List<OrderItem> createOrderItems(List<CreateOrderCommandRequest.OrderItemRequest> items) {
        return items.stream()
                .map(this::toOrderItem)
                .toList();

    }

    private OrderItem toOrderItem(CreateOrderCommandRequest.OrderItemRequest commandItem) {

        ProductId productId = ProductId.of(UUID.fromString(commandItem.productId()));

        Product productRoot = this.productRepository
                .findById(productId.value())
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        Quantity quantity = Quantity.of(commandItem.quantity());

        return OrderItem.from(productRoot, quantity);
    }

    private OrderNumber generateOrderNumber() {
        int sequence = (int) (System.currentTimeMillis() % 1000);
        return OrderNumber.generate(sequence);
    }
}
