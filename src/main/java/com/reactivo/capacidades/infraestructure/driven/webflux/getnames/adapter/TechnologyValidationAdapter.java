package com.reactivo.capacidades.infraestructure.driven.webflux.getnames.adapter;

import com.reactivo.capacidades.application.ports.out.TechnologyValidationGateway;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class TechnologyValidationAdapter implements TechnologyValidationGateway {

    private final WebClient webClient;

    public TechnologyValidationAdapter(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://localhost:8080/api").build();
    }

    @Override
    public Mono<List<String>> fetchExistingTechnologies() {
        return webClient.get()
                .uri("/names")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<String>>() {});
    }
}
