package com.fsad.autowiring.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * AppConfig – Task 5b  (Java-based configuration)
 *
 * @Configuration  → Marks this class as a Spring configuration source.
 *                   Replaces the XML <beans> file entirely.
 *
 * @ComponentScan  → Tells Spring where to look for @Component classes.
 *                   Spring scans the given base package and registers all
 *                   classes annotated with @Component / @Service / @Repository
 *                   as beans in the IoC container automatically.
 */
@Configuration
@ComponentScan(basePackages = "com.fsad.autowiring.model")
public class AppConfig {
    /*
     * No explicit @Bean methods needed here.
     * Spring discovers Student and Certification automatically via
     * component scanning and wires them together via @Autowired.
     */
}
