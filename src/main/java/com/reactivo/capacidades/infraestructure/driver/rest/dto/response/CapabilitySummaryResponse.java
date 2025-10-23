package com.reactivo.capacidades.infraestructure.driver.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class CapabilitySummaryResponse {
    private String id;
    private String name;
    private String description;
    private List<TechnologySummary> technologies;
}
