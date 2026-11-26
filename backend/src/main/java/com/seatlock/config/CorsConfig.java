package com.seatlock.config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.web.servlet.config.annotation.*;
@Configuration
public class CorsConfig implements WebMvcConfigurer {
 @Value("${seatlock.frontend-origin}") private String origin;
 @Override public void addCorsMappings(CorsRegistry registry){
  registry.addMapping("/api/**").allowedOrigins(origin,"http://localhost:5500")
   .allowedMethods("GET","POST","PUT","DELETE","OPTIONS").allowedHeaders("*");
 }
}
