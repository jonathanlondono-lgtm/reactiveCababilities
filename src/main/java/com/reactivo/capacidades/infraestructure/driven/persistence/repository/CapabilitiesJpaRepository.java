package com.reactivo.capacidades.infraestructure.driven.persistence.repository;

import com.reactivo.capacidades.infraestructure.driven.persistence.entity.CapabilitiesEntity;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.CrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface CapabilitiesJpaRepository extends CrudRepository<CapabilitiesEntity, UUID> {

    @Query("INSERT INTO capabilities (id, name, description) VALUES (:id, :name, :description)")
    Mono<Void> saveCapability(UUID id, String name, String description);

    @Query("SELECT * FROM capabilities ORDER BY name ASC LIMIT :size OFFSET :offset")
    Flux<CapabilitiesEntity> findPagedAsc(int size, int offset);

    @Query("SELECT * FROM capabilities ORDER BY name DESC LIMIT :size OFFSET :offset")
    Flux<CapabilitiesEntity> findPagedDesc(int size, int offset);

    @Query("SELECT COUNT(*) FROM capabilities")
    Mono<Long> countAllReactive();
}
