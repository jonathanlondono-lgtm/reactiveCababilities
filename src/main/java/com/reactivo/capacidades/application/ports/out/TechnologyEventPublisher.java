package com.reactivo.capacidades.application.ports.out;

import com.reactivo.capacidades.domain.model.Capabilities;
import reactor.core.publisher.Mono;

public interface TechnologyEventPublisher {
    Mono<Void> publishTechnologies(Capabilities capabilities);
}