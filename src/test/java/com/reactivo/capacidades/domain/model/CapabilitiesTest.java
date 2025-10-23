package com.reactivo.capacidades.domain.model;

import com.reactivo.capacidades.domain.exception.DomainValidationException;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class CapabilitiesTest {

    private List<Technology> techs(int count) {
        return java.util.stream.IntStream.range(0, count)
                .mapToObj(i -> Technology.of("Tech" + i))
                .toList();
    }

    @Test
    void crearCapacidadExitosa() {
        Capabilities cap = Capabilities.create(
                UUID.randomUUID().toString(),
                "Nombre",
                "Descripción",
                techs(3)
        );
        assertEquals("Nombre", cap.getName());
        assertEquals("Descripción", cap.getDescription());
        assertEquals(3, cap.getTechnologies().size());
    }

    @Test
    void errorPorMenosDeTresTecnologias() {
        Exception ex = assertThrows(DomainValidationException.class, () ->
                Capabilities.create(UUID.randomUUID().toString(), "Nombre", "Desc", techs(2))
        );
        assertTrue(ex.getMessage().contains("al menos 3 tecnologías"));
    }

    @Test
    void errorPorMasDeVeinteTecnologias() {
        Exception ex = assertThrows(DomainValidationException.class, () ->
                Capabilities.create(UUID.randomUUID().toString(), "Nombre", "Desc", techs(21))
        );
        assertTrue(ex.getMessage().contains("más de 20 tecnologías"));
    }

    @Test
    void errorPorNombreVacio() {
        Exception ex = assertThrows(DomainValidationException.class, () ->
                Capabilities.create(UUID.randomUUID().toString(), " ", "Desc", techs(3))
        );
        assertTrue(ex.getMessage().contains("name es requerido"));
    }

    @Test
    void errorPorDescripcionVacia() {
        Exception ex = assertThrows(DomainValidationException.class, () ->
                Capabilities.create(UUID.randomUUID().toString(), "Nombre", " ", techs(3))
        );
        assertTrue(ex.getMessage().contains("description es requerido"));
    }

    @Test
    void forListingPermiteMenosDeTresTecnologias() {
        Capabilities cap = Capabilities.forListing(
                UUID.randomUUID().toString(),
                "Nombre",
                "Descripción",
                techs(1)
        );
        assertEquals(1, cap.getTechnologies().size());
    }
}

