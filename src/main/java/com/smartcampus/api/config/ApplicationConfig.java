package com.smartcampus.api.config;

// Import JAX-RS annotation to define base URI path
import jakarta.ws.rs.ApplicationPath;

// Import Jersey configuration class
import org.glassfish.jersey.server.ResourceConfig;

// All requests will start with: /api/v1
@ApplicationPath("/api/v1")
public class ApplicationConfig extends ResourceConfig {

    /**
     * Constructor of the ApplicationConfig class.
     * This runs when the application starts.
     */
    public ApplicationConfig() {
        packages("com.smartcampus.api"); 
    }
}