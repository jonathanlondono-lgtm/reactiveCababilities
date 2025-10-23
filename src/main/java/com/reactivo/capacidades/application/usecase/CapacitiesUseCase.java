package com.reactivo.capacidades.application.usecase;

import com.reactivo.capacidades.application.ports.in.CapacitiesService;
import com.reactivo.capacidades.application.ports.out.CapabilitiesRepository;
import com.reactivo.capacidades.application.ports.out.TechnologyEventPublisher;
import com.reactivo.capacidades.application.ports.out.TechnologyValidationGateway;
import com.reactivo.capacidades.domain.exception.DomainValidationException;
import com.reactivo.capacidades.domain.model.Capabilities;
import com.reactivo.capacidades.domain.model.Technology;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class CapacitiesUseCase implements CapacitiesService {

    private final CapabilitiesRepository capabilitiesRepository;
    private final TechnologyValidationGateway technologyValidationGateway;
    private final TechnologyEventPublisher technologyEventPublisher;

    @Autowired
    public CapacitiesUseCase(CapabilitiesRepository capabilitiesRepository, TechnologyValidationGateway technologyValidationGateway, TechnologyEventPublisher technologyEventPublisher) {
        this.capabilitiesRepository = capabilitiesRepository;
        this.technologyValidationGateway = technologyValidationGateway;
        this.technologyEventPublisher = technologyEventPublisher;
    }

    @Override
    public Mono<Capabilities> register(String name, String description, List<String> technologies) {
        return technologyValidationGateway.fetchExistingTechnologies()
                .flatMap(existingTechnologies -> {
                    List<String> invalidTechnologies = technologies.stream()
                            .filter(tech -> !existingTechnologies.contains(tech))
                            .collect(Collectors.toList());

                    if (!invalidTechnologies.isEmpty()) {
                        return Mono.error(new DomainValidationException("Tecnologías inválidas: " + invalidTechnologies, invalidTechnologies));
                    }

                    List<Technology> technologyList = technologies.stream()
                            .map(Technology::of)
                            .collect(Collectors.toList());

                    Capabilities capabilities = Capabilities.of(name, description, technologyList);

                    return capabilitiesRepository.save(capabilities)
                            .flatMap(saved -> technologyEventPublisher.publishTechnologies(saved).thenReturn(saved));
                });
    }
}
