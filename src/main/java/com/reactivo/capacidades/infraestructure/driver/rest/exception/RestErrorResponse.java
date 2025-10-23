package com.reactivo.capacidades.infraestructure.driver.rest.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RestErrorResponse {
    private int status;
    private String error;
    private String message;
    private String path;
    private String requestId;
    private OffsetDateTime timestamp;
    private Object details;

    public RestErrorResponse(int status, String error, String message, String path, String requestId, Object details) {
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
        this.requestId = requestId;
        this.timestamp = OffsetDateTime.now();
        this.details = details;
    }

    public RestErrorResponse(int status, String error, String message, String path, String requestId) {
        this(status, error, message, path, requestId, null);
    }
}
