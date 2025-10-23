package com.reactivo.capacidades.infraestructure.driver.rest.controller;

import com.reactivo.capacidades.application.ports.in.CapacitiesService;
import com.reactivo.capacidades.infraestructure.driver.rest.dto.request.CreateCapabilityRequest;
import com.reactivo.capacidades.infraestructure.driver.rest.dto.response.CapabilityResponse;
import com.reactivo.capacidades.infraestructure.driver.rest.mapper.CapabilitiesRestMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/capabilities")
@Tag(name = "Registro de capacidades", description = "Endpoints para registrar nuevas capacidades")
public class RegisterCapabilitiesController {

    private final CapacitiesService capacitiesService;

    public RegisterCapabilitiesController(CapacitiesService capacitiesService) {
        this.capacitiesService = capacitiesService;
    }

    @PostMapping
    @Operation(summary = "Registrar una nueva capacidad", description = "Crea una nueva capacidad con nombre, descripción y tecnologías asociadas",
        responses = {
            @ApiResponse(responseCode = "201", description = "Capacidad creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida o datos incorrectos")
        })
    public Mono<ResponseEntity<CapabilityResponse>> registerCapability(@RequestBody CreateCapabilityRequest request) {
        request.validate();
        return capacitiesService.register(request.getName(), request.getDescription(), request.getTechnologies())
                .flatMap(capabilities -> CapabilitiesRestMapper.toResponse(Mono.just(capabilities)))
                .map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response));
    }
}