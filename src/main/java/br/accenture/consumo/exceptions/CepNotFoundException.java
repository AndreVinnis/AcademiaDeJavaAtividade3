package br.accenture.consumo.exceptions;

// Autor: André Vinícius Barros Macambira
public class CepNotFoundException extends RuntimeException {
    public CepNotFoundException(String message) {
        super(message);
    }
}
