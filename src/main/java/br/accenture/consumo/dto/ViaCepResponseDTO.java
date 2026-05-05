package br.accenture.consumo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

// Autor: André Vinícius Barros Macambira
public record ViaCepResponseDTO(
        @NotBlank @Pattern(regexp = "\\d{5}-\\d{3}") String cep,
        @NotBlank String logradouro,
        String complemento,
        String unidade,
        @NotBlank String bairro,
        @NotBlank String localidade,
        @NotBlank String uf,
        String estado,
        String regiao,
        String ibge,
        String gia,
        String ddd,
        String siafi,
        Boolean erro
) {}
