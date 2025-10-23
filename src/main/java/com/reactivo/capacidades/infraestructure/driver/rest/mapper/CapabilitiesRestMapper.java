package com.reactivo.capacidades.infraestructure.driver.rest.mapper;

import com.reactivo.capacidades.domain.model.Capabilities;
import com.reactivo.capacidades.domain.model.Technology;
import com.reactivo.capacidades.infraestructure.driver.rest.dto.request.CreateCapabilityRequest;
import com.reactivo.capacidades.infraestructure.driver.rest.dto.response.CapabilityResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public final class CapabilitiesRestMapper {

    private CapabilitiesRestMapper() {}

    public static Mono<Capabilities> toDomain(Mono<CreateCapabilityRequest> requestMono) {
        return requestMono.flatMap(request ->
                Flux.fromIterable(request.getTechnologies())
                        .map(Technology::of)
                        .collectList()
                        .map(technologies -> Capabilities.of(request.getName(), request.getDescription(), technologies))
        );
    }

    public static Mono<CapabilityResponse> toResponse(Mono<Capabilities> capabilitiesMono) {
        return capabilitiesMono.flatMap(capabilities ->
                Flux.fromIterable(capabilities.getTechnologies())
                        .map(Technology::getName)
                        .collectList()
                        .map(technologies -> new CapabilityResponse(
                                capabilities.getId(),
                                capabilities.getName(),
                                capabilities.getDescription(),
                                technologies
                        ))
        );
    }
}
