package com.lyalencar.parking_management.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringDocOpenApiConfig {
    @Bean
    public OpenAPI openAPI(){
        return new OpenAPI()
                .info(
                        new Info()
                                .title("REST API - Spring parking management")
                                .description("API for vehicles parking management")
                                .license(new License().name("MIT License").url("mit-license.org"))
                                .contact(new Contact().name("Lucas Yohan").email("lucalen.y@live.com"))
                );
    }
}
