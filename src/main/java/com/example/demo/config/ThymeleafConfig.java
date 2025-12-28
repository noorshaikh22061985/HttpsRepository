package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.demo.thymeleaf.CustomDialect;

@Configuration
public class ThymeleafConfig {

    @Bean
    public CustomDialect entelensDialect() {
        return new CustomDialect();
    }
}
