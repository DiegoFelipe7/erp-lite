package com.sofka.erplite.domain.shared.ports;

import com.sofka.erplite.domain.shared.ddd.DomainEvent;

public interface EventPublisherPort {
    void publish(DomainEvent event);
}
