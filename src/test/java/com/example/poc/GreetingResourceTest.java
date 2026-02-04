package com.example.poc;

import org.junit.jupiter.api.Test;

import javax.ws.rs.core.Response;  // <-- use javax, not jakarta

import static org.junit.jupiter.api.Assertions.*;

public class GreetingResourceTest {

    @Test
    void positiveTest_validName_returnsGreeting() {
        // ARRANGE
        GreetingResource resource = new GreetingResource("TestApp");

        // ACT
        Response response = resource.greet("John");

        // ASSERT
        assertEquals(200, response.getStatus());
        assertEquals("Hello John from TestApp", response.getEntity());
    }

    @Test
    void negativeTest_emptyName_returnsBadRequest() {
        // ARRANGE
        GreetingResource resource = new GreetingResource("TestApp");

        // ACT
        Response response = resource.greet("");

        // ASSERT
        assertEquals(400, response.getStatus());
        assertEquals("Name cannot be empty", response.getEntity());
    }
}
