package com.example.jwtdemo.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration // Marks this class as a Spring configuration class
public class OpenApiConfig {

    @Bean // Registers OpenAPI configuration in Spring context
    public OpenAPI customOpenAPI() {

        // Name of the security scheme used in Swagger
        final String securitySchemeName = "bearerAuth";

        return new OpenAPI()
                // Basic API metadata shown in Swagger UI
                .info(new Info()
                        .title("JWT Demo API")
                        .version("1.0"))

                // Applies JWT security globally to APIs
                .addSecurityItem(
                        new SecurityRequirement().addList(securitySchemeName)
                )

                // Defines JWT Bearer authentication scheme
                .components(
                        new Components()
                                .addSecuritySchemes(
                                        securitySchemeName,
                                        new SecurityScheme()
                                                .name("Authorization") // HTTP header name
                                                .type(SecurityScheme.Type.HTTP) // HTTP authentication
                                                .scheme("bearer") // Bearer token scheme
                                                .bearerFormat("JWT") // Token format
                                )
                );
    }
}
