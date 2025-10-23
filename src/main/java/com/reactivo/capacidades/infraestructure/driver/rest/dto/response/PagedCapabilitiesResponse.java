package com.reactivo.capacidades.infraestructure.driver.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class PagedCapabilitiesResponse {
    private List<CapabilitySummaryResponse> content; // Lista de capacidades
    private long totalElements; // Total de elementos
    private int page; // Página actual
    private int size; // Tamaño de la página
}
