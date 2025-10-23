package com.reactivo.capacidades.infraestructure.driven.rabbitmq.mapper;

import com.reactivo.capacidades.domain.model.Capabilities;
import com.reactivo.capacidades.domain.model.Technology;
import com.reactivo.capacidades.infraestructure.driven.rabbitmq.dto.CapabilityTechnologiesEventDto;
import com.reactivo.capacidades.infraestructure.driven.rabbitmq.dto.TechnologyResponse;

import java.util.List;
import java.util.stream.Collectors;

public final class CapabilityTechnologiesEventMapper {
    private CapabilityTechnologiesEventMapper() {}

    public static CapabilityTechnologiesEventDto toEventDto(Capabilities capabilities) {
        List<TechnologyResponse> techDtos = capabilities.getTechnologies().stream()
                .map(tech -> new TechnologyResponse(tech.getName()))
                .collect(Collectors.toList());
        return new CapabilityTechnologiesEventDto(capabilities.getId(), techDtos);
    }
}

