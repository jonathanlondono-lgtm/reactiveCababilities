package com.reactivo.capacidades.infraestructure.driven.persistence.adapter;

import com.reactivo.capacidades.domain.model.Capabilities;
import com.reactivo.capacidades.domain.model.PagedResult;
import com.reactivo.capacidades.infraestructure.driven.persistence.entity.CapabilitiesEntity;
import com.reactivo.capacidades.infraestructure.driven.persistence.repository.CapabilitiesJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.List;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class CapabilitiesAdapterTest {
    private CapabilitiesJpaRepository jpaRepository;
    private CapabilitiesAdapter adapter;

    @BeforeEach
    void setUp() {
        jpaRepository = mock(CapabilitiesJpaRepository.class);
        adapter = new CapabilitiesAdapter(jpaRepository);
    }

    @Test
    void saveLlamaRepositorioYRetornaDominio() {
        Capabilities cap = Capabilities.forListing(UUID.randomUUID().toString(), "Nombre", "Desc", List.of());
        CapabilitiesEntity entity = mock(CapabilitiesEntity.class);
        when(entity.getId()).thenReturn(UUID.randomUUID());
        // Simula el mapeo a entidad
        // El método toEntity no se prueba aquí, solo el flujo
        when(jpaRepository.saveCapability(any(), anyString(), anyString())).thenReturn(Mono.empty());
        Mono<Capabilities> result = adapter.save(cap);
        assertEquals(cap, result.block());
        verify(jpaRepository).saveCapability(any(), anyString(), anyString());
    }

    @Test
    void listLlamaRepositorioAscYRetornaPaginado() {
        CapabilitiesEntity entity = mock(CapabilitiesEntity.class);
        when(entity.getId()).thenReturn(UUID.randomUUID());
        when(entity.getName()).thenReturn("Nombre");
        when(entity.getDescription()).thenReturn("Desc");
        when(jpaRepository.findPagedAsc(anyInt(), anyInt())).thenReturn(Flux.just(entity));
        Mono<PagedResult<Capabilities>> result = adapter.list(0, 10, "name", "asc");
        PagedResult<Capabilities> paged = result.block();
        assertNotNull(paged);
        assertFalse(paged.getContent().isEmpty());
        verify(jpaRepository).findPagedAsc(anyInt(), anyInt());
    }
}

