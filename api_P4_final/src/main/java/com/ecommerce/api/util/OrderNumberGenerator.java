package com.ecommerce.api.util;

import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicInteger;

@Component
public class OrderNumberGenerator {

    private final AtomicInteger counter = new AtomicInteger(1000);

    public String generate() {
        return "ORD-" + counter.incrementAndGet();
    }
}
