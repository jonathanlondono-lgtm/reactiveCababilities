package com.reactivo.capacidades.application.ports.out;

import java.util.List;
import reactor.core.publisher.Mono;


public interface TechnologyValidationGateway {
    Mono<List<String>> fetchExistingTechnologies();
}
