package br.accenture.consumo.dto;

import java.time.Instant;

// Autor: André Vinícius Barros Macambira
public record StandardError(
        Instant timestamp,
        Integer status,
        String error,
        String message,
        String path
) {}
