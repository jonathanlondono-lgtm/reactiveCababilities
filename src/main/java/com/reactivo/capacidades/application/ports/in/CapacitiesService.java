package com.reactivo.capacidades.application.ports.in;

import com.reactivo.capacidades.domain.model.Capabilities;
import reactor.core.publisher.Mono;

import java.util.List;

public interface CapacitiesService {
    Mono<Capabilities> register(String name, String description, List<String> technologies);
}
