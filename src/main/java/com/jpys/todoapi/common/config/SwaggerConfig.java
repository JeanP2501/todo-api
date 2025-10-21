package com.jpys.todoapi.common.config;

import java.util.List;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;

@Configuration
public class SwaggerConfig {
	
	@Value("${springdoc.swagger-ui.path}")
	private String swaggerServerUrl;
	
	private static final String SECURITY_SCHEME_NAME = "bearerAuth";
	
    @Bean
    public GroupedOpenApi api() {
        return GroupedOpenApi.builder()
                .group("API")
                .pathsToMatch("/**")
                .build();
    }
    
    @Bean
    public OpenAPI customOpenAPI() {
        Server prodServer = new Server()
                .url(swaggerServerUrl)
                .description("Servidor en producción");

        return new OpenAPI()
                .info(new Info().title("API CRM").version("v1.1"))
                .servers(List.of(prodServer))
                .components(new Components().addSecuritySchemes(SECURITY_SCHEME_NAME,
                        new SecurityScheme()
                                .name(SECURITY_SCHEME_NAME)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")));
    }

}
