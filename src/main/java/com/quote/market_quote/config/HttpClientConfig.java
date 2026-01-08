package com.quote.market_quote.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.http.HttpClient;

@Configuration
public class HttpClientConfig {

    @Bean("httpClient")
    public HttpClient httpClient() {
        return HttpClient.newBuilder()
                .build();
    }

}
