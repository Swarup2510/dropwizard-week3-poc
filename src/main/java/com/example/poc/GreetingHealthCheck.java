package com.example.poc;

import com.codahale.metrics.health.HealthCheck;

public class GreetingHealthCheck extends HealthCheck {

    @Override
    protected Result check() {
        return Result.healthy();
    }
}
