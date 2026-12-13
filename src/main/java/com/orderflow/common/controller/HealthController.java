package com.orderflow.common.controller;

import com.orderflow.common.config.OrderFlowProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {

    private final OrderFlowProperties properties;

    public HealthController(OrderFlowProperties properties) {
        this.properties = properties;
    }

    @GetMapping("/api/health")
    public Map<String, Object> health() {
        return Map.of(
                "application", properties.applicationName(),
                "status", "UP",
                "environment", properties.environment(),
                "version", properties.version(),
                "paymentEnabled", properties.paymentEnabled()
        );
    }
}