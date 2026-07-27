package com.example.countrycxs.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI countryApi() {

        return new OpenAPI()
                .info(new Info()
                        .title("Country CXS API")
                        .description("Country CXS REST API")
                        .version("1.0")
                        .contact(new Contact()
                                .name("OpenAI Demo")
                                .email("demo@example.com")));
    }

}