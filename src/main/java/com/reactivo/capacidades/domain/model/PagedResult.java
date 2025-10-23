package com.reactivo.capacidades.domain.model;

import java.util.List;
import java.util.Objects;

public class PagedResult<T> {
    private final List<T> content;
    private final long totalElements;
    private final int page;
    private final int size;

    public PagedResult(List<T> content, long totalElements, int page, int size) {
        this.content = Objects.requireNonNull(content, "content cannot be null");
        this.totalElements = totalElements;
        this.page = page;
        this.size = size;
    }

    public List<T> getContent() { return content; }
    public long getTotalElements() { return totalElements; }
    public int getPage() { return page; }
    public int getSize() { return size; }
}