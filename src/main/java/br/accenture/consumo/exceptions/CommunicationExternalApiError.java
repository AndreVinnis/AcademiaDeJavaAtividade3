package br.accenture.consumo.exceptions;

// Autor: André Vinícius Barros Macambira
public class CommunicationExternalApiError extends RuntimeException {
    public CommunicationExternalApiError(String message) {
        super(message);
    }
}
