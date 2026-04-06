package com.dashboard.finance.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.*;
import io.swagger.v3.oas.annotations.security.*;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Finance Dashboard API",
                version = "1.0",
                description = "REST API documentation for the Finance Dashboard backend system. " +
                        "This project supports role-based access control, financial record management, " +
                        "dashboard analytics, filtering, validation, and JWT-based authentication.",
                contact = @Contact(
                        name = "Rahul Kumar",
                        email = "rahulkumar.230501@gmail.com"
                ),
                summary = "This documentation includes APIs for authentication, user role management, " +
                        "financial records CRUD, dashboard summaries, filtering " +
                        "validation, and secure JWT access."
        ),
        security = @SecurityRequirement(name = "bearerAuth")
)
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT"
)
public class ApiDocConfig {
}