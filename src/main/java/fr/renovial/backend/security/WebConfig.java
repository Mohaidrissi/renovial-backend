package fr.renovial.backend.security;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    // Adresses du front autorisées à appeler l'API (séparées par des virgules).
    // En développement : localhost sur n'importe quel port (Vite prend 5174 si 5173 est déjà pris).
    // En production : CORS_ORIGINS=https://www.renovial.fr
    @Value("${application.cors.origines}")
    private String[] origines;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns(origines)
                .allowedMethods("GET", "PUT", "POST", "DELETE")
                .allowedHeaders("*")
                .exposedHeaders("*")
                .allowCredentials(false)
                .maxAge(3600);

    }
}
