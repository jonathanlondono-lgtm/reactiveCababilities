package com.reactivo.capacidades.infraestructure.driven.webflux.getlist.adapter;

import com.reactivo.capacidades.infraestructure.driven.webflux.getlist.dto.CapabilityTechnologyResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClient.ResponseSpec;
import org.springframework.web.reactive.function.client.WebClient.RequestHeadersUriSpec;
import org.springframework.web.reactive.function.client.WebClient.RequestHeadersSpec;
import reactor.core.publisher.Flux;
import java.util.List;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CapabilityTechnologiesQueryAdapterTest {
    private WebClient.Builder webClientBuilder;
    private WebClient webClient;
    private CapabilityTechnologiesQueryAdapter adapter;

    @BeforeEach
    void setUp() {
        webClientBuilder = mock(WebClient.Builder.class);
        webClient = mock(WebClient.class);
        when(webClientBuilder.baseUrl(anyString())).thenReturn(webClientBuilder);
        when(webClientBuilder.build()).thenReturn(webClient);
        adapter = new CapabilityTechnologiesQueryAdapter(webClientBuilder);
    }

    @Test
    @SuppressWarnings("unchecked")
    void fetchTechnologiesByCapabilitiesRetornaDTOs() {
        WebClient.RequestHeadersUriSpec uriSpec = mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.ResponseSpec responseSpec = mock(WebClient.ResponseSpec.class);
        when(webClient.get()).thenReturn(uriSpec);
        when(uriSpec.retrieve()).thenReturn(responseSpec);
        CapabilityTechnologyResponse dto = new CapabilityTechnologyResponse(UUID.randomUUID(), List.of("Java", "Spring"));
        when(responseSpec.bodyToFlux(eq(CapabilityTechnologyResponse.class))).thenReturn(Flux.just(dto));

        Flux<CapabilityTechnologyResponse> result = adapter.fetchTechnologiesByCapabilities(List.of("id1", "id2"));
        List<CapabilityTechnologyResponse> dtos = result.collectList().block();
        assertEquals(1, dtos.size());
        assertEquals(dto.getTechnologyNames(), dtos.get(0).getTechnologyNames());
    }
}
