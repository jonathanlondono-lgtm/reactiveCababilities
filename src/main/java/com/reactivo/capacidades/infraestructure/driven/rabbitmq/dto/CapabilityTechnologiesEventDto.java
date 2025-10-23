package com.reactivo.capacidades.infraestructure.driven.rabbitmq.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class CapabilityTechnologiesEventDto {
    private String capabilityId;
    private List<TechnologyResponse> technologies;
}

