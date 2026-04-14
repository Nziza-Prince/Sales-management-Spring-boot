package com.nziza.sales_mgmt.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "Sales & Inventory Management API",
        version = "1.0",
        description = "Complete REST API for Sales and Inventory Management System with JWT Authentication",
        contact = @Contact(
            name = "Sales Management Team",
            email = "support@sales.com"
        )
    ),
    servers = {
        @Server(url = "http://localhost:8081", description = "Local Server"),
        @Server(url = "http://localhost:8080", description = "Local Server (Alt)")
    }
)
@SecurityScheme(
    name = "bearerAuth",
    description = "JWT Authentication",
    scheme = "bearer",
    type = SecuritySchemeType.HTTP,
    bearerFormat = "JWT",
    in = SecuritySchemeIn.HEADER
)
public class OpenApiConfig {
}
