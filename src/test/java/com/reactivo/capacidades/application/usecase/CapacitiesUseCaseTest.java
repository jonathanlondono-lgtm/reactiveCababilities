package com.reactivo.capacidades.application.usecase;

import com.reactivo.capacidades.application.ports.out.CapabilitiesRepository;
import com.reactivo.capacidades.application.ports.out.TechnologyEventPublisher;
import com.reactivo.capacidades.application.ports.out.TechnologyValidationGateway;
import com.reactivo.capacidades.domain.exception.DomainValidationException;
import com.reactivo.capacidades.domain.model.Capabilities;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CapacitiesUseCaseTest {
    private CapabilitiesRepository capabilitiesRepository;
    private TechnologyValidationGateway technologyValidationGateway;
    private TechnologyEventPublisher technologyEventPublisher;
    private CapacitiesUseCase useCase;

    @BeforeEach
    void setUp() {
        capabilitiesRepository = mock(CapabilitiesRepository.class);
        technologyValidationGateway = mock(TechnologyValidationGateway.class);
        technologyEventPublisher = mock(TechnologyEventPublisher.class);
        useCase = new CapacitiesUseCase(capabilitiesRepository, technologyValidationGateway, technologyEventPublisher);
    }

    @Test
    void registroExitosoConTecnologiasValidas() {
        List<String> techs = List.of("Java", "Spring", "Docker");
        when(technologyValidationGateway.fetchExistingTechnologies()).thenReturn(Mono.just(techs));
        when(capabilitiesRepository.save(any())).thenReturn(Mono.just(mock(Capabilities.class)));
        when(technologyEventPublisher.publishTechnologies(any())).thenReturn(Mono.empty());

        Mono<Capabilities> result = useCase.register("Capacidad", "Descripción", techs);
        assertDoesNotThrow(() -> result.block());
        verify(capabilitiesRepository).save(any());
        verify(technologyEventPublisher).publishTechnologies(any());
    }

    @Test
    void errorPorTecnologiasInvalidas() {
        List<String> techs = List.of("Java", "Spring", "InvalidTech");
        when(technologyValidationGateway.fetchExistingTechnologies()).thenReturn(Mono.just(List.of("Java", "Spring", "Docker")));

        Mono<Capabilities> result = useCase.register("Capacidad", "Descripción", techs);
        DomainValidationException ex = assertThrows(DomainValidationException.class, result::block);
        assertTrue(ex.getMessage().contains("Tecnologías inválidas"));
    }
}
