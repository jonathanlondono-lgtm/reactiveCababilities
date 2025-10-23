package com.reactivo.capacidades.infraestructure.driver.rest.mapper;

import com.reactivo.capacidades.domain.model.Capabilities;
import com.reactivo.capacidades.domain.model.PagedResult;
import com.reactivo.capacidades.domain.model.Technology;
import com.reactivo.capacidades.infraestructure.driver.rest.dto.response.CapabilitySummaryResponse;
import com.reactivo.capacidades.infraestructure.driver.rest.dto.response.PagedCapabilitiesResponse;
import com.reactivo.capacidades.infraestructure.driver.rest.dto.response.TechnologySummary;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper para convertir modelos de dominio a DTOs de respuesta para capacidades paginadas.
 */
@Component
public class CapabilitiesResponseMapper {

    /**
     * Convierte el resultado paginado de dominio a DTO de respuesta paginada
     */
    public PagedCapabilitiesResponse toPagedResponse(PagedResult<Capabilities> pagedResult) {
        List<CapabilitySummaryResponse> content = pagedResult.getContent().stream()
                .map(this::toCapabilitySummaryResponse)
                .collect(Collectors.toList());
        return new PagedCapabilitiesResponse(
                content,
                pagedResult.getTotalElements(),
                pagedResult.getPage(),
                pagedResult.getSize()
        );
    }

    /**
     * Convierte una capacidad de dominio a su DTO de respuesta resumida
     */
    public CapabilitySummaryResponse toCapabilitySummaryResponse(Capabilities capabilities) {
        List<TechnologySummary> techs = capabilities.getTechnologies().stream()
                .map(tech -> new TechnologySummary(tech.getName()))
                .collect(Collectors.toList());
        return new CapabilitySummaryResponse(
                capabilities.getId(),
                capabilities.getName(),
                capabilities.getDescription(),
                techs
        );
    }
}

