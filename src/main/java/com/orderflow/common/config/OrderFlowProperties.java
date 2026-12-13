package com.orderflow.common.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "orderflow")
public record OrderFlowProperties(
        String environment,
        String applicationName,
        String version,
        boolean paymentEnabled
) {}