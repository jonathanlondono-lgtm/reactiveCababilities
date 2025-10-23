package com.reactivo.capacidades.domain.model;

import com.reactivo.capacidades.domain.exception.DomainValidationException;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

public final class Capabilities {

    private final String id;
    private final String name;
    private final String description;
    private final List<Technology> technologies;

    private static final int MIN_TECH = 3;
    private static final int MAX_TECH = 20;

    private Capabilities(String id, String name, String description, List<Technology> technologies) {
        this.id = Objects.requireNonNull(id, "id no puede ser null");
        this.name = validateText(name, "name");
        this.description = validateText(description, "description");
        this.technologies = Collections.unmodifiableList(new ArrayList<>(Objects.requireNonNull(technologies, "technologies no puede ser null")));
        validateInvariants(this.technologies);
    }

    public static Capabilities forListing(String id, String name, String description, List<Technology> technologies) {
        String finalId = (id == null || id.trim().isEmpty()) ? UUID.randomUUID().toString() : id.trim();
        return new Capabilities(finalId, name, description, technologies, false);
    }

    // Constructor especial para el listado (sin validación)
    Capabilities(String id, String name, String description, List<Technology> technologies, boolean validate) {
        this.id = Objects.requireNonNull(id, "id no puede ser null");
        this.name = validateText(name, "name");
        this.description = validateText(description, "description");
        this.technologies = Collections.unmodifiableList(new ArrayList<>(Objects.requireNonNull(technologies, "technologies no puede ser null")));
        if (validate) validateInvariants(this.technologies);
    }

    private static String validateText(String text, String fieldName) {
        if (text == null || text.trim().isEmpty()) {
            throw new DomainValidationException(fieldName + " es requerido y no puede estar vacío");
        }
        return text.trim();
    }

    private static void validateInvariants(List<Technology> techs) {
        if (techs.size() < MIN_TECH) {
            throw new DomainValidationException(String.format("Una capacidad debe tener al menos %d tecnologías (actual: %d)", MIN_TECH, techs.size()));
        }
        if (techs.size() > MAX_TECH) {
            throw new DomainValidationException(String.format("Una capacidad no puede tener más de %d tecnologías (actual: %d)", MAX_TECH, techs.size()));
        }
        // Check duplicates by normalized name
        Set<String> seen = new LinkedHashSet<>();
        for (Technology t : techs) {
            String normalized = t.getName().toLowerCase();
            if (!seen.add(normalized)) {
                throw new DomainValidationException("No se permiten tecnologías repetidas: " + t.getName());
            }
        }
    }

    // Fábrica para crear una nueva Capabilities (genera id si es null o vacío)
    public static Capabilities create(String id, String name, String description, List<Technology> technologies) {
        String finalId = (id == null || id.trim().isEmpty()) ? UUID.randomUUID().toString() : id.trim();
        return new Capabilities(finalId, name, description, technologies);
    }

    public static Capabilities of(String name, String description, List<Technology> technologies) {
        return create(null, name, description, technologies);
    }



    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    /** Devuelve una lista inmutable de tecnologías */
    public List<Technology> getTechnologies() {
        return technologies;
    }

    // equals/hashCode basados en id (identidad de la entidad)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Capabilities that = (Capabilities) o;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Capabilities{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", technologies=" + technologies +
                '}';
    }
}
