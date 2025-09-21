package com.example.avaliacao.dto;

import jakarta.validation.constraints.*;

public class NotaDTO {
    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("10.0")
    private Double nota;

    public Double getNota() { return nota; }
    public void setNota(Double nota) { this.nota = nota; }
}
