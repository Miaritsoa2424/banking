package com.banque.orchestrator.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.banque.orchestrator.service")
public class AppConfig {
    // Configuration des services
}