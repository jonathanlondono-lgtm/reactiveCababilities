package com.reactivo.capacidades.infraestructure.driven.webflux.getlist.adapter;

import com.reactivo.capacidades.application.ports.out.CapabilityTechnologiesQuery;
import com.reactivo.capacidades.infraestructure.driven.webflux.getlist.dto.CapabilityTechnologyResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.util.List;

@Component
public class CapabilityTechnologiesQueryAdapter implements CapabilityTechnologiesQuery {

    private final WebClient webClient;

    public CapabilityTechnologiesQueryAdapter(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://localhost:8080/api/capabilities/relations").build();
    }

    @Override
    public Flux<CapabilityTechnologyResponse> fetchTechnologiesByCapabilities(List<String> capabilityIds) {
        return webClient.get()
                .retrieve()
                .bodyToFlux(CapabilityTechnologyResponse.class);
    }
}
