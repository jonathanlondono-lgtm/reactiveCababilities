package com.reactivo.capacidades.infraestructure.driven.webflux.getlist.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
public class CapabilityTechnologyResponse {
    private UUID capabilityId;
    private List<String> technologyNames;
}
