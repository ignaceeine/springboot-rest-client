package sn.codeur.springbootrestclient.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import feign.FeignException;
import feign.RetryableException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RetryableException.class)
    public ResponseEntity<Map<String, Object>> handleServiceIndisponible(RetryableException e) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(Map.of(
                        "erreur", "Service produit injoignable",
                        "detail", e.getMessage()));
    }

    @ExceptionHandler(FeignException.class)
    public ResponseEntity<Map<String, Object>> handleFeign(FeignException e) {
        // status() vaut -1 quand aucune réponse HTTP n'a été reçue
        HttpStatus status = e.status() > 0
                ? HttpStatus.valueOf(e.status())
                : HttpStatus.BAD_GATEWAY;

        return ResponseEntity.status(status)
                .body(Map.of(
                        "erreur", "Appel au service produit en échec",
                        "statut", status.value(),
                        "detail", e.contentUTF8().isBlank() ? e.getMessage() : e.contentUTF8()));
    }
}
