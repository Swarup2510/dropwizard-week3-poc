package com.example.poc;

import io.dropwizard.Configuration;
import com.fasterxml.jackson.annotation.JsonProperty;

public class GreetingConfiguration extends Configuration {

    @JsonProperty
    private String appName;

    public String getAppName() {
        return appName;
    }
}
