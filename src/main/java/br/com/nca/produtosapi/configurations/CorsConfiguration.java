package br.com.nca.produtosapi.configurations;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfiguration implements WebMvcConfigurer {

    @Value("${cors.allowed}")
    private String[] corsAllowed;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry
                .addMapping("/**")
                .allowedOrigins(corsAllowed)
                .allowedMethods("GET", "POST", "PUT", "DELETE","PATCH","OPTIONS","HEAD")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}