package com.sofka.erplite.application.commands.product;

import com.sofka.erplite.domain.interfaces.ICommandHandler;
import com.sofka.erplite.domain.models.product.Product;
import com.sofka.erplite.domain.models.product.ports.out.ProductRepositoryPort;
import com.sofka.erplite.domain.models.product.vo.ProductId;
import com.sofka.erplite.domain.shared.exception.ProductNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class DeactivateProductCommandHandler implements ICommandHandler<DesactiveCommandRequest, Void> {
    private final ProductRepositoryPort productRepository;

    @Override
    public Void handle(DesactiveCommandRequest command) {
        Product product = findByIdProduct(command.productId());
        product.deactivate();
        productRepository.save(product);
        return null;
    }

    @Override
    public Class<DesactiveCommandRequest> getCommandType() {
        return DesactiveCommandRequest.class;
    }

    private Product findByIdProduct(String productId) {
        ProductId id = ProductId.of(UUID.fromString(productId));
        return productRepository.findById(id.value())
                .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + productId));
    }
}
