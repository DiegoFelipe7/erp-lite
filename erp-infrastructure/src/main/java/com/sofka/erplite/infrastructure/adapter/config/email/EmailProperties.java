package com.sofka.erplite.infrastructure.adapter.config.email;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "mail")
public record EmailProperties(
        String host,
        String email,
        String companyName,
        String password
) {
}
