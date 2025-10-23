package com.reactivo.capacidades.infraestructure.driven.persistence.adapter;

import com.reactivo.capacidades.application.ports.out.CapabilitiesRepository;
import com.reactivo.capacidades.domain.model.Capabilities;
import com.reactivo.capacidades.domain.model.PagedResult;
import com.reactivo.capacidades.infraestructure.driven.persistence.entity.CapabilitiesEntity;
import com.reactivo.capacidades.infraestructure.driven.persistence.mapper.CapabilitiesMapper;
import com.reactivo.capacidades.infraestructure.driven.persistence.repository.CapabilitiesJpaRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

@Component
public class CapabilitiesAdapter implements CapabilitiesRepository {

    private final CapabilitiesJpaRepository jpaRepository;

    public CapabilitiesAdapter(CapabilitiesJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Mono<Capabilities> save(Capabilities capabilities) {
        CapabilitiesEntity entity = CapabilitiesMapper.toEntity(capabilities);
        UUID id = entity.getId();

        return jpaRepository.saveCapability(entity.getId(), entity.getName(), entity.getDescription())
                .thenReturn(capabilities);
    }

    @Override
    public Mono<PagedResult<Capabilities>> list(int page, int size, String sortBy, String direction) {
        int offset = page * size;
        Flux<CapabilitiesEntity> entities;
        if ("desc".equalsIgnoreCase(direction)) {
            entities = jpaRepository.findPagedDesc(size, offset);
        } else {
            entities = jpaRepository.findPagedAsc(size, offset);
        }
        return entities
            .map(CapabilitiesMapper::toDomainForList)
            .collectList()
            .zipWith(jpaRepository.countAllReactive())
            .map(tuple -> new PagedResult<>(tuple.getT1(), tuple.getT2(), page, size));
    }

    @Override
    public Mono<Capabilities> findById(String id) {

        UUID uuid = UUID.fromString(id);
        return Mono.fromCallable(() -> jpaRepository.findById(uuid))
                .flatMap(optionalEntity -> Mono.justOrEmpty(optionalEntity))
                .map(entity -> CapabilitiesMapper.toDomain(entity, List.of()));    }

    @Override
    public Mono<Long> count() {
        return null;
    }
}
