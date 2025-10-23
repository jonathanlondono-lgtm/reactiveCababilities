package com.reactivo.capacidades.application.usecase;

import com.reactivo.capacidades.application.ports.out.CapabilitiesRepository;
import com.reactivo.capacidades.application.ports.out.CapabilityTechnologiesQuery;
import com.reactivo.capacidades.domain.model.Capabilities;
import com.reactivo.capacidades.domain.model.PagedResult;
import com.reactivo.capacidades.infraestructure.driven.webflux.getlist.dto.CapabilityTechnologyResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.List;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class ListCapabilitiesUseCaseTest {
    private CapabilitiesRepository capabilitiesRepository;
    private CapabilityTechnologiesQuery capabilityTechnologiesQuery;
    private ListCapabilitiesUseCase useCase;

    @BeforeEach
    void setUp() {
        capabilitiesRepository = mock(CapabilitiesRepository.class);
        capabilityTechnologiesQuery = mock(CapabilityTechnologiesQuery.class);
        useCase = new ListCapabilitiesUseCase(capabilitiesRepository, capabilityTechnologiesQuery);
    }

    @Test
    void listadoConTecnologiasAsociadas() {
        String id1 = UUID.randomUUID().toString();
        String id2 = UUID.randomUUID().toString();
        Capabilities cap1 = Capabilities.forListing(id1, "Cap1", "Desc1", List.of());
        Capabilities cap2 = Capabilities.forListing(id2, "Cap2", "Desc2", List.of());
        PagedResult<Capabilities> paged = new PagedResult<>(List.of(cap1, cap2), 2, 0, 10);
        when(capabilitiesRepository.list(anyInt(), anyInt(), anyString(), anyString())).thenReturn(Mono.just(paged));

        CapabilityTechnologyResponse resp1 = new CapabilityTechnologyResponse(UUID.fromString(id1), List.of("Java", "Spring", "Docker"));
        CapabilityTechnologyResponse resp2 = new CapabilityTechnologyResponse(UUID.fromString(id2), List.of("Kotlin", "MongoDB", "Redis"));
        when(capabilityTechnologiesQuery.fetchTechnologiesByCapabilities(anyList())).thenReturn(Flux.fromIterable(List.of(resp1, resp2)));

        Mono<PagedResult<Capabilities>> result = useCase.list(0, 10, "name", "asc");
        PagedResult<Capabilities> pagedResult = result.block();
        assertNotNull(pagedResult);
        assertEquals(2, pagedResult.getContent().size());
        assertEquals(3, pagedResult.getContent().get(0).getTechnologies().size());
        assertEquals("Java", pagedResult.getContent().get(0).getTechnologies().get(0).getName());
    }

    @Test
    void listadoSinTecnologiasNoFalla() {
        String id1 = UUID.randomUUID().toString();
        Capabilities cap1 = Capabilities.forListing(id1, "Cap1", "Desc1", List.of());
        PagedResult<Capabilities> paged = new PagedResult<>(List.of(cap1), 1, 0, 10);
        when(capabilitiesRepository.list(anyInt(), anyInt(), anyString(), anyString())).thenReturn(Mono.just(paged));
        when(capabilityTechnologiesQuery.fetchTechnologiesByCapabilities(anyList())).thenReturn(Flux.empty());

        Mono<PagedResult<Capabilities>> result = useCase.list(0, 10, "name", "asc");
        PagedResult<Capabilities> pagedResult = result.block();
        assertNotNull(pagedResult);
        assertEquals(1, pagedResult.getContent().size());
        assertTrue(pagedResult.getContent().get(0).getTechnologies().isEmpty());
    }
}
