package com.sofka.erplite.application.commands.product;

import com.sofka.erplite.domain.interfaces.ICommandHandler;
import com.sofka.erplite.domain.models.product.Product;
import com.sofka.erplite.domain.models.product.ports.out.ImageStoragePort;
import com.sofka.erplite.domain.models.product.ports.out.ProductRepositoryPort;
import com.sofka.erplite.domain.models.product.vo.*;
import com.sofka.erplite.domain.shared.ports.EventPublisherPort;
import com.sofka.erplite.domain.shared.vo.Money;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Currency;

@Component
@RequiredArgsConstructor
@Slf4j
public class CreateProductCommandHandler implements ICommandHandler<CreateProductCommandRequest, String> {
    private final ProductRepositoryPort productRepository;
    private final ImageStoragePort imageStoragePort;
    private final EventPublisherPort eventPublisher;

    @Override
    public String handle(CreateProductCommandRequest command) {
        SKU sku = SKU.of(command.sku());

        if (productRepository.findBySku(sku.value()).isPresent()) {
            throw new IllegalArgumentException("SKU already exists: " + sku.value());
        }

        ProductImage image = imageStoragePort.upload(
                command.imageName(),
                command.imageData()
        );

        Product product = mapToProduct(command, image, sku);

        senEventMessage(product);
        
        return productRepository.save(product).getId().toString();
    }


    @Override
    public Class<CreateProductCommandRequest> getCommandType() {
        return CreateProductCommandRequest.class;
    }

    private Product mapToProduct(
            CreateProductCommandRequest command,
            ProductImage image,
            SKU sku
    ) {


        return Product.create(
                sku,
                ProductName.of(command.name()),
                command.description(),
                Money.of(command.price(), Currency.getInstance(command.currency())),
                Stock.of(command.stock()),
                CategoryReference.of(command.categoryId()),
                image,
                command.createdBy()
        );
    }


    private void senEventMessage(Product product) {
        product.getDomainEvents().forEach(event -> {
            log.info("[CreateProductCommandHandler] Publicando evento: {} - {}", event.getClass().getSimpleName(), event);
            eventPublisher.publish(event);
        });

        product.clearDomainEvents();
    }
}
