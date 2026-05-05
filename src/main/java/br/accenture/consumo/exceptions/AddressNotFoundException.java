package br.accenture.consumo.exceptions;

// Autor: André Vinícius Barros Macambira
public class AddressNotFoundException extends RuntimeException {
    public AddressNotFoundException(String message) {
        super(message);
    }
}
