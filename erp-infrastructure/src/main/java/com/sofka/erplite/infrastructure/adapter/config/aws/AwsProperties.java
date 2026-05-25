package com.sofka.erplite.infrastructure.adapter.config.aws;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "aws.s3")
public record AwsProperties(
    String endpoint,
    String region,
    String accessKey,
    String secretKey,
    String bucketName,
    Boolean pathStyleEnabled
) {
    public String getBucketUrl(){
        return String.format("%s/%s", endpoint, bucketName);
    }
}
