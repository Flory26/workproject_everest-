package com.general.workProject.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import java.util.ArrayList;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter configurazioneCors() {

        CorsConfiguration config = new CorsConfiguration();

        config.setAllowCredentials(true);

        ArrayList<String> urls = new ArrayList<String>();
        urls.add("http://localhost:5173");
        urls.add("http://localhost:3000");
        urls.add("http://127.0.0.1");
        config.setAllowedOrigins(urls);

        config.addAllowedHeader("*");
        config.addAllowedMethod("*");

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }
}