package com.reactivo.capacidades.application.ports.out;

import com.reactivo.capacidades.infraestructure.driven.webflux.getlist.dto.CapabilityTechnologyResponse;
import reactor.core.publisher.Flux;

import java.util.List;

public interface CapabilityTechnologiesQuery {
    Flux<CapabilityTechnologyResponse> fetchTechnologiesByCapabilities(List<String> capabilityIds);

}
