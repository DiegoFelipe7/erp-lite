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
public class UpdateStockCommandHandler implements ICommandHandler<UpdateStockCommandRequest, Void> {
    private final ProductRepositoryPort productRepository;

    @Override
    public Void handle(UpdateStockCommandRequest command) {
        Product product = findByIdProduct(command.productId());
        if (command.isIncrease()) {
            product.incrementStock(command.quantity(), command.reason());
        } else {
            product.decrementStock(command.quantity(), command.reason());
        }
        productRepository.save(product);
        return null;
    }

    @Override
    public Class<UpdateStockCommandRequest> getCommandType() {
        return UpdateStockCommandRequest.class;
    }

    private Product findByIdProduct(String productId) {
        ProductId id = ProductId.of(UUID.fromString(productId));
        return productRepository.findById(id.value())
                .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + productId));
    }
}
