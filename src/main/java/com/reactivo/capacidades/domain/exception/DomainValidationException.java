package com.reactivo.capacidades.domain.exception;

import java.util.List;


public class DomainValidationException extends RuntimeException {
    private final List<String> invalidTechnologies;

    public DomainValidationException(String message) {
        super(message);
        this.invalidTechnologies = null;
    }

    public DomainValidationException(String message, List<String> invalidTechnologies) {
        super(message);
        this.invalidTechnologies = invalidTechnologies;
    }

    public DomainValidationException(String message, Throwable cause) {
        super(message, cause);
        this.invalidTechnologies = null;
    }

    public List<String> getInvalidTechnologies() {
        return invalidTechnologies;
    }
}