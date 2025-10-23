package com.reactivo.capacidades.infraestructure.driver.rest.exception;

/*
import com.reactivo.capacidades.domain.exception.DomainValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.converter.HttpMessageConversionException;
import org.springframework.web.server.ServerWebExchange;

import java.time.OffsetDateTime;
import java.util.UUID;

@RestControllerAdvice
public class GlobalRestExceptionHandler {

    @ExceptionHandler(DomainValidationException.class)
    public ResponseEntity<RestErrorResponse> handleDomainValidation(DomainValidationException ex, ServerWebExchange exchange) {
        RestErrorResponse error = new RestErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                ex.getMessage(),
                exchange.getRequest().getPath().value(),
                UUID.randomUUID().toString(),
                ex.getInvalidTechnologies()
        );
        error.setTimestamp(OffsetDateTime.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RestErrorResponse> handleValidationException(MethodArgumentNotValidException ex, ServerWebExchange exchange) {
        RestErrorResponse error = new RestErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                "Error de validación en los datos enviados.",
                exchange.getRequest().getPath().value(),
                UUID.randomUUID().toString(),
                ex.getBindingResult().getFieldErrors()
        );
        error.setTimestamp(OffsetDateTime.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<RestErrorResponse> handleNotReadable(HttpMessageNotReadableException ex, ServerWebExchange exchange) {
        RestErrorResponse error = new RestErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                "El cuerpo de la petición no es válido o está mal formado.",
                exchange.getRequest().getPath().value(),
                UUID.randomUUID().toString(),
                null
        );
        error.setTimestamp(OffsetDateTime.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<RestErrorResponse> handleResponseStatus(ResponseStatusException ex, ServerWebExchange exchange) {
        RestErrorResponse error = new RestErrorResponse(
                ex.getStatusCode().value(),
                ex.getStatusCode().toString(),
                ex.getReason(),
                exchange.getRequest().getPath().value(),
                UUID.randomUUID().toString(),
                null
        );
        error.setTimestamp(OffsetDateTime.now());
        return ResponseEntity.status(ex.getStatusCode()).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<RestErrorResponse> handleGeneric(Exception ex, ServerWebExchange exchange) {
        String mensajeError = ex.getMessage() != null ? ex.getMessage() : "Ha ocurrido un error inesperado.";
        String tipoError = ex.getClass().getSimpleName();
        RestErrorResponse error = new RestErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal Server Error",
                tipoError + ": " + mensajeError,
                exchange.getRequest().getPath().value(),
                UUID.randomUUID().toString(),
                null
        );
        error.setTimestamp(OffsetDateTime.now());
        // Log completo del error para depuración
        ex.printStackTrace();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
*/
