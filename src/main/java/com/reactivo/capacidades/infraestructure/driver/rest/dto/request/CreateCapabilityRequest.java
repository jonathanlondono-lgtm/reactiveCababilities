package com.reactivo.capacidades.infraestructure.driver.rest.dto.request;

import com.reactivo.capacidades.domain.exception.DomainValidationException;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateCapabilityRequest {
    private String name;
    private String description;
    private List<String> technologies;

    public void validate() {
        if (technologies == null || technologies.size() < 3) {
            throw new DomainValidationException("Una capacidad debe tener al menos 3 tecnologías.");
        }
        if (technologies.size() > 20) {
            throw new DomainValidationException("Una capacidad no puede tener más de 20 tecnologías.");
        }
        Set<String> uniqueTechnologies = new LinkedHashSet<>(technologies);
        if (uniqueTechnologies.size() != technologies.size()) {
            throw new DomainValidationException("No se permiten tecnologías repetidas.");
        }
    }
}
