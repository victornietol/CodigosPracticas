package com.example.SpringBoot_MySQL_UUID_prueba.exceptions;

public class TituloAlreadyExistsException extends RuntimeException {
    public TituloAlreadyExistsException(String message) {
        super(message);
    }
}
