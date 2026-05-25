package com.sofka.erplite.infrastructure.adapter.config.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.web.client.RestClient;

@Configuration
@EnableConfigurationProperties(RestProperties.class)
@Slf4j
@RequiredArgsConstructor
public class RestClientConfig {
    private final RestProperties properties;

    @Bean
    public RestClient restTemplate() {
        return RestClient.builder()
                .baseUrl(properties.baseUrl())
                .requestInterceptors(interceptors -> {
                    interceptors.add(loggingInterceptor());
                    interceptors.add(errorLoggingInterceptor());
                })
                .defaultHeaders(headers -> {
                    headers.set(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);
                    headers.set(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE);
                })
                .build();
    }

    private ClientHttpRequestInterceptor loggingInterceptor() {
        return (req, body, exe) -> {
            log.info("Calling Jsonplaceholder API");
            log.info("Method: {}", req.getMethod());
            log.info("URI: {}", req.getURI());
            log.info("Headers: {}", req.getHeaders());

            final long startTime = System.currentTimeMillis();
            final long endTime;
            try {
                var res = exe.execute(req, body);
                endTime = System.currentTimeMillis() - startTime;

                log.info("Status: {} ms", res.getStatusCode());
                log.info("Execution time: {} ms", endTime);
                return res;
            } catch (Exception e) {
                log.error("Error calling Jsonplaceholder API", e);
                throw e;
            }
        };
    }

    private ClientHttpRequestInterceptor errorLoggingInterceptor() {
        return (req, body, exe) -> {
            try {
                return exe.execute(req, body);
            } catch (Exception e) {
                log.error("Error message: {}", e.getMessage());
                throw e;
            }
        };

    }
}
