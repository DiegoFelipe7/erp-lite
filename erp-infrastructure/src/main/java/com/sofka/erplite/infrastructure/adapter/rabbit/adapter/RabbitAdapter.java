package com.sofka.erplite.infrastructure.adapter.rabbit.adapter;

import com.sofka.erplite.domain.models.product.events.ProductCreated;
import com.sofka.erplite.domain.shared.ddd.DomainEvent;
import com.sofka.erplite.domain.shared.ports.EventPublisherPort;
import com.sofka.erplite.infrastructure.adapter.config.rabbit.RabbitMqConfig;
import com.sofka.erplite.infrastructure.adapter.rabbit.dto.ProductCreatedMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RabbitAdapter implements EventPublisherPort {
    private final RabbitTemplate rabbitTemplate;

    @Override
    public void publish(DomainEvent event) {
        if (event instanceof ProductCreated) {
            var mapper = toMsg((ProductCreated) event);
            rabbitTemplate.convertAndSend(
                    RabbitMqConfig.EXCHANGE,
                    RabbitMqConfig.ROUTING_KEY,
                    mapper
            );
        } else {
            throw new UnsupportedOperationException("Evento no soportado: " + event.getClass());
        }
    }

    private ProductCreatedMessage toMsg(ProductCreated event) {
        return new ProductCreatedMessage(
                event.productId().value().toString(),
                event.sku().value(),
                event.name().value(),
                event.price().amount(),
                event.price().currency().getCurrencyCode(),
                event.timestamp(),
                event.description(),
                event.stock().value(),
                event.category().categoryId(),
                event.image() != null ? event.image().imageUrl() : null,
                event.active()
        );
    }
}
