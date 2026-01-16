package com.cep.projeto.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ClienteDTO {

    @JsonProperty
    @Schema(example = "Caio Magalhães")
    @NotBlank
    @Size(min = 3, max = 50)
    private String nome;
    @JsonProperty
    @Schema(example = "71931000")
    @NotBlank
    @Pattern(regexp = "\\d{8}")
    private String cep;

    public ClienteDTO() {
    }

    public ClienteDTO(String nome, String cep) {
        this.nome = nome;
        this.cep = cep;
    }

    public String getNome() {
        return nome;
    }

    public String getCep() {
        return cep;
    }
}
