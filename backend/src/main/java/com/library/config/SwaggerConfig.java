package com.library.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    private static final String SECURITY_SCHEME_NAME = "BearerAuth";

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                // Use a relative server URL so Swagger UI always sends requests to the
                // same origin it was loaded from.  This means:
                //   • localhost:8080  → requests go to http://localhost:8080
                //   • Render (https)  → requests go to https://…onrender.com
                // No hardcoded scheme or host, so Mixed Content errors are impossible.
                .addServersItem(new Server()
                        .url("/")
                        .description("Current host (works on localhost and Render)"))
                .info(new Info()
                        .title("Library Management System API")
                        .description("""
                                Production-ready REST API for a Library Management System.
                                
                                **API Version:** v1 — all endpoints are prefixed with `/api/v1/`
                                
                                **Roles:**
                                - `ADMIN` — full access (including user management)
                                - `LIBRARIAN` — manage books, issue/return
                                - `USER` — browse books
                                
                                **Authentication:** Use `/api/v1/auth/login` to obtain a JWT, then click
                                *Authorize* and enter `Bearer <token>`.
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Library Team")
                                .email("admin@library.com"))
                        .license(new License()
                                .name("MIT")
                                .url("https://opensource.org/licenses/MIT")))
                .addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME))
                .components(new Components()
                        .addSecuritySchemes(SECURITY_SCHEME_NAME,
                                new SecurityScheme()
                                        .name(SECURITY_SCHEME_NAME)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("Enter the JWT token obtained from /auth/login")));
    }
}
