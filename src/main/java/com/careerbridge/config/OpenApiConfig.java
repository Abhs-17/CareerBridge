package com.careerbridge.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "CareerBridge API",
        description = "Job posting and application platform",
        version = "v1",
        contact = @Contact(name = "CareerBridge Team", email = "admin@CareerBridge.com")
    )
)
public class OpenApiConfig {
}
