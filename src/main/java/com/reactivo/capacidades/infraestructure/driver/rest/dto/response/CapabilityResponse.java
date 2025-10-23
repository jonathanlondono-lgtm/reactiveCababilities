package com.reactivo.capacidades.infraestructure.driver.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CapabilityResponse {
    private String id;
    private String name;
    private String description;
    private List<String> technologies;
}
