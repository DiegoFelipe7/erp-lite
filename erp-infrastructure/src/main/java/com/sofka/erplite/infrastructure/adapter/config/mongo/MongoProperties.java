package com.sofka.erplite.infrastructure.adapter.config.mongo;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "spring.data.mongodb")
public record MongoProperties(
        String host,
        int port,
        String database,
        String username,
        String password,
        String authenticationDatabase
) {
}
