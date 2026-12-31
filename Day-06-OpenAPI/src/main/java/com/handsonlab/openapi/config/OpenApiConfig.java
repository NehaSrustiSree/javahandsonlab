package com.handsonlab.openapi.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(
        title = "Student Management API",
        version = "1.0.0",
        description = "CRUD operations for the Spring REST hands-on lab"
))
public class OpenApiConfig {
}
