package com.sofka.erplite.infrastructure.config.mongo;

import com.mongodb.MongoClientSettings;
import com.mongodb.MongoCredential;
import com.mongodb.ServerAddress;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration;

import java.util.Collections;

@Configuration
@EnableConfigurationProperties(MongoProperties.class)
public class MongoConfig extends AbstractMongoClientConfiguration {

    private final MongoProperties mongoProperties;

    public MongoConfig(MongoProperties mongoProperties) {
        this.mongoProperties = mongoProperties;
    }

    @Bean
    @Override
    public @NonNull MongoClient mongoClient() {
        MongoCredential credential = MongoCredential.createCredential(
                mongoProperties.username(),
                mongoProperties.authenticationDatabase(),
                mongoProperties.password().toCharArray()
        );

        ServerAddress serverAddress = new ServerAddress(
                mongoProperties.host(),
                mongoProperties.port()
        );

        MongoClientSettings clientSettings = MongoClientSettings.builder()
                .applyToClusterSettings(builder -> builder.hosts(Collections.singletonList(serverAddress)))
                .credential(credential)
                .build();

        return MongoClients.create(clientSettings);
    }

    @Override
    protected @NonNull String getDatabaseName() {
        return mongoProperties.database();
    }
}
