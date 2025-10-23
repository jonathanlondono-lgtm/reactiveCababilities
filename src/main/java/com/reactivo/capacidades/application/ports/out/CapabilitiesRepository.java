package com.reactivo.capacidades.application.ports.out;

import com.reactivo.capacidades.domain.model.Capabilities;
import com.reactivo.capacidades.domain.model.PagedResult;
import reactor.core.publisher.Mono;

public interface CapabilitiesRepository {

    Mono<Capabilities> save(Capabilities capabilities);

    Mono<PagedResult<Capabilities>> list(int page, int size, String sortBy, String direction);

    Mono<Capabilities> findById(String id);

    Mono<Long> count();
}