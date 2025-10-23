package com.reactivo.capacidades.infraestructure.driver.rest.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ListCapabilitiesRequest {
    private int page; // Número de página
    private int size; // Tamaño de la página
    private String sortBy; // Campo por el cual ordenar (e.g., "name", "technologiesCount")
    private String direction; // Dirección del orden ("asc" o "desc")
}
