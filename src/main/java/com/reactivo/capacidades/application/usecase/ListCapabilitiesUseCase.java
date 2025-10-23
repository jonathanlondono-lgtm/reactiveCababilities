package com.reactivo.capacidades.application.usecase;

import com.reactivo.capacidades.application.ports.in.ListCapabilitiesQuery;
import com.reactivo.capacidades.application.ports.out.CapabilitiesRepository;
import com.reactivo.capacidades.application.ports.out.CapabilityTechnologiesQuery;
import com.reactivo.capacidades.domain.model.Capabilities;
import com.reactivo.capacidades.domain.model.PagedResult;
import com.reactivo.capacidades.domain.model.Technology;
import com.reactivo.capacidades.infraestructure.driven.webflux.getlist.dto.CapabilityTechnologyResponse;
import reactor.core.publisher.Mono;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;


@Component
public class ListCapabilitiesUseCase implements ListCapabilitiesQuery {

    private final CapabilitiesRepository capabilitiesRepository;
    private final CapabilityTechnologiesQuery capabilityTechnologiesQuery;


    public ListCapabilitiesUseCase(CapabilitiesRepository capabilitiesRepository,
                                   CapabilityTechnologiesQuery capabilityTechnologiesQuery) {
        this.capabilitiesRepository = capabilitiesRepository;
        this.capabilityTechnologiesQuery = capabilityTechnologiesQuery;
    }


    @Override
    public Mono<PagedResult<Capabilities>> list(int page, int size, String sortBy, String direction) {
        return capabilitiesRepository.list(page, size, sortBy, direction)
            .flatMap(pagedResult -> {
                List<Capabilities> capabilitiesList = pagedResult.getContent();
                List<String> capabilityIds = capabilitiesList.stream()
                        .map(Capabilities::getId)
                        .collect(Collectors.toList());

                return capabilityTechnologiesQuery.fetchTechnologiesByCapabilities(capabilityIds)
                        .collectList()
                        .map(techResponses -> {
                            List<Capabilities> result = capabilitiesList.stream().map(cap -> {
                                CapabilityTechnologyResponse techDto = techResponses.stream()
                                        .filter(dto -> dto.getCapabilityId().toString().equals(cap.getId()))
                                        .findFirst()
                                        .orElse(null);

                                List<Technology> techs = techDto != null
                                        ? techDto.getTechnologyNames().stream().map(Technology::of).collect(Collectors.toList())
                                        : List.of();

                                return Capabilities.forListing(
                                        cap.getId(),
                                        cap.getName(),
                                        cap.getDescription(),
                                        techs
                                );
                            }).collect(Collectors.toList());

                            return new PagedResult<>(result, pagedResult.getTotalElements(), pagedResult.getPage(), pagedResult.getSize());
                        });
            });
    }
}
