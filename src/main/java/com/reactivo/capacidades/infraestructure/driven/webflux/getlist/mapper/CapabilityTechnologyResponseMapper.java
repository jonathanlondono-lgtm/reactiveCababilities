package com.reactivo.capacidades.infraestructure.driven.webflux.getlist.mapper;

import com.reactivo.capacidades.domain.model.Capabilities;
import com.reactivo.capacidades.domain.model.Technology;
import com.reactivo.capacidades.infraestructure.driven.webflux.getlist.dto.CapabilityTechnologyResponse;

import java.util.List;
import java.util.stream.Collectors;

public final class CapabilityTechnologyResponseMapper {
    private CapabilityTechnologyResponseMapper() {}

    public static Capabilities toDomain(CapabilityTechnologyResponse dto, String name, String description) {
        List<Technology> techs = dto.getTechnologyNames().stream()
                .map(Technology::of)
                .collect(Collectors.toList());
        return Capabilities.create(
                dto.getCapabilityId().toString(),
                name,
                description,
                techs
        );
    }
}
