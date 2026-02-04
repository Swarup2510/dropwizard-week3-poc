package com.example.poc;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Path("/greet")
@Produces(MediaType.APPLICATION_JSON)
public class GreetingResource {

    private static final Logger log = LoggerFactory.getLogger(GreetingResource.class);
    private final String appName;

    public GreetingResource(String appName) {
        this.appName = appName;
    }

    @GET
    public Response greet(@QueryParam("name") String name) {
        log.info("Request started");

        if (name == null || name.trim().isEmpty()) {
            log.error("Name is empty");
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Name cannot be empty")
                    .build();
        }

        String message = "Hello " + name + " from " + appName;

        log.info("Request completed");
        return Response.ok(message).build();
    }
}
