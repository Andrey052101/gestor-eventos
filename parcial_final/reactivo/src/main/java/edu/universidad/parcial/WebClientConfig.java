package edu.universidad.parcial;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
@Configuration
public class WebClientConfig {
    @Bean
    public WebClient cliente(WebClient.Builder builder, @Value("${demo.fuente.url}") String url) {
        return builder.baseUrl(url).build();
    }
}
