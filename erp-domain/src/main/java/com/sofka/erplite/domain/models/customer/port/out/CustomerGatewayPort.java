package com.sofka.erplite.domain.models.customer.port.out;

import com.sofka.erplite.domain.models.customer.CustomerInfo;

import java.util.Optional;

public interface CustomerGatewayPort {
    Optional<CustomerInfo> findById(Long id);
    boolean existById(Long id);
}
