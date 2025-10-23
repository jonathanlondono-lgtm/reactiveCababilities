package com.reactivo.capacidades.domain.model;


import com.reactivo.capacidades.domain.exception.DomainValidationException;

import java.util.Objects;
import java.util.UUID;

public final class Technology {

    private final String id;
    private final String name;

    private Technology(String id, String name) {
        this.id = Objects.requireNonNull(id, "id no puede ser null");
        this.name = validateName(name);
    }

    public static Technology of(String name) {
        return create(null, name);
    }

    public static Technology create(String id, String name) {
        String finalId = (id == null || id.trim().isEmpty()) ? UUID.randomUUID().toString() : id.trim();
        return new Technology(finalId, name);
    }

    private static String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new DomainValidationException("El nombre de la tecnología es requerido");
        }
        return name.trim();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Technology that = (Technology) o;
        return name.equalsIgnoreCase(that.name);
    }

    @Override
    public int hashCode() {
        return name.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return "Technology{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
