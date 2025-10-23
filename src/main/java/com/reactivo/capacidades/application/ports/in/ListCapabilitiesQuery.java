package com.reactivo.capacidades.application.ports.in;

import com.reactivo.capacidades.domain.model.PagedResult;
import com.reactivo.capacidades.domain.model.Capabilities;
import reactor.core.publisher.Mono;

public interface ListCapabilitiesQuery {
    Mono<PagedResult<Capabilities>> list(int page, int size, String sortBy, String direction);
}

