package com.sofka.erplite.infrastructure.adapter.config.aws;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3Configuration;

@Configuration
@EnableConfigurationProperties(AwsProperties.class)
@Slf4j
public class S3AwsConfig {

    @Bean
    public S3Client s3Client(AwsProperties awsConfig) {
        log.info("Configuring AWS S3 bucket");
        var credentials = AwsBasicCredentials.create(
                awsConfig.accessKey(),
                awsConfig.secretKey()
        );

        var s3Config = S3Configuration.builder()
                .pathStyleAccessEnabled(awsConfig.pathStyleEnabled())
                .build();

        return S3Client.builder()
                .region(Region.of(awsConfig.region()))
                .credentialsProvider(StaticCredentialsProvider.create(credentials))
                .serviceConfiguration(s3Config)
                .build();
    }
}
