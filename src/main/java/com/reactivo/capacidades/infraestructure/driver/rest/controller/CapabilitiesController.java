package com.reactivo.capacidades.infraestructure.driver.rest.controller;

import com.reactivo.capacidades.application.ports.in.ListCapabilitiesQuery;
import com.reactivo.capacidades.infraestructure.driver.rest.dto.request.ListCapabilitiesRequest;
import com.reactivo.capacidades.infraestructure.driver.rest.dto.response.PagedCapabilitiesResponse;
import com.reactivo.capacidades.infraestructure.driver.rest.mapper.CapabilitiesResponseMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/capabilities")
@Tag(name = "Listado de capacidades", description = "Endpoints para consultar capacidades paginadas y sus tecnologías")
public class CapabilitiesController {

    private final ListCapabilitiesQuery listCapabilitiesQuery;
    private final CapabilitiesResponseMapper capabilitiesResponseMapper;

    public CapabilitiesController(ListCapabilitiesQuery listCapabilitiesQuery,
                                  CapabilitiesResponseMapper capabilitiesResponseMapper) {
        this.listCapabilitiesQuery = listCapabilitiesQuery;
        this.capabilitiesResponseMapper = capabilitiesResponseMapper;
    }


    @PostMapping("/list")
    @Operation(summary = "Listar capacidades paginadas", description = "Devuelve una lista paginada de capacidades con sus tecnologías asociadas",
        responses = {
            @ApiResponse(responseCode = "200", description = "Listado paginado de capacidades"),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida")
        })
    public Mono<PagedCapabilitiesResponse> listCapabilities(@RequestBody ListCapabilitiesRequest request) {
        return listCapabilitiesQuery.list(
                request.getPage(),
                request.getSize(),
                request.getSortBy(),
                request.getDirection()
        ).map(capabilitiesResponseMapper::toPagedResponse);
    }
}
