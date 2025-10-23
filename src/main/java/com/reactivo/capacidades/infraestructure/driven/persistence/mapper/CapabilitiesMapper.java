package com.reactivo.capacidades.infraestructure.driven.persistence.mapper;

import com.reactivo.capacidades.domain.model.Capabilities;
import com.reactivo.capacidades.domain.model.Technology;
import com.reactivo.capacidades.infraestructure.driven.persistence.entity.CapabilitiesEntity;

import java.util.List;
import java.util.stream.Collectors;
import java.util.UUID;

public final class CapabilitiesMapper {
    private CapabilitiesMapper() {}

    public static Capabilities toDomain(CapabilitiesEntity entity, List<String> technologies) {
        if (entity == null) return null;
        List<Technology> techList = technologies.stream()
                .map(Technology::of)
                .collect(Collectors.toList());
        return Capabilities.create(
                entity.getId() != null ? entity.getId().toString() : null,
                entity.getName(),
                entity.getDescription(),
                techList
        );
    }

    public static CapabilitiesEntity toEntity(Capabilities capabilities) {
        if (capabilities == null) return null;
        return new CapabilitiesEntity(
                capabilities.getId() != null ? UUID.fromString(capabilities.getId()) : null,
                capabilities.getName(),
                capabilities.getDescription()
        );
    }

    public static Capabilities toDomainForList(CapabilitiesEntity entity) {
        if (entity == null) return null;
        // No valida cantidad mínima de tecnologías
        return Capabilities.forListing(
            entity.getId() != null ? entity.getId().toString() : null,
            entity.getName(),
            entity.getDescription(),
            List.of() // Tecnologías vacías
        );
    }
}