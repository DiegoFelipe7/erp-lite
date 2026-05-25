package com.sofka.erplite.infrastructure.adapter.api.adapter;

import com.sofka.erplite.domain.models.customer.CustomerInfo;
import com.sofka.erplite.domain.models.customer.port.out.CustomerGatewayPort;
import com.sofka.erplite.infrastructure.adapter.api.dto.UserDTO;
import com.sofka.erplite.infrastructure.adapter.api.mapper.CustomerMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Optional;


@Slf4j
@Component
@RequiredArgsConstructor
public class ExternalAdapter implements CustomerGatewayPort {
    private final RestClient restClient;
    private final CustomerMapper customerMapper;

    @Override
    public Optional<CustomerInfo> findById(Long id) {
        var response = restClient.get()
                .uri("users/{id}", id)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                    log.error("Error on client side: {}", req);
                })
                .onStatus(HttpStatusCode::is5xxServerError, (req, res) -> {
                    log.error("Error on server side: {}", req);
                })
                .body(UserDTO.class);

        return Optional.ofNullable(response).map(customerMapper::toMapper);
    }

    @Override
    public boolean existById(Long id) {
        return false;
    }
}
