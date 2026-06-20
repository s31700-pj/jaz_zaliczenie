package com.pjwstk.jaz_31700_nbp;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HttpClientErrorException.class)
    public ResponseEntity<String> handleNbpException(HttpClientErrorException ex) {
        return ResponseEntity.status(ex.getStatusCode()).body("Błąd NBP API: " + ex.getStatusText());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneralException(Exception ex) {
        return ResponseEntity.internalServerError().body("Wystąpił błąd serwera: " + ex.getMessage());
    }
}