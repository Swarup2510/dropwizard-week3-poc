package com.example.poc;

import io.dropwizard.Application;
import io.dropwizard.setup.Environment;

public class GreetingApplication extends Application<GreetingConfiguration> {

    public static void main(String[] args) throws Exception {
        new GreetingApplication().run(args);
    }

    @Override
public void run(GreetingConfiguration configuration, Environment environment) {

    GreetingResource resource =
            new GreetingResource(configuration.getAppName());

    environment.jersey().register(resource);
    environment.healthChecks().register("greeting", new GreetingHealthCheck());
}

}
