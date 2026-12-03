package com.abarrotes.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Datos de entrada para registrar o actualizar una categoría")
public record CategoriaRequest(
        @Schema(description = "Nombre único de la categoría", example = "Bebidas", maxLength = 50)
        @NotBlank @Size(max = 50) String nombre,
        @Schema(description = "Descripción opcional de la categoría",
                example = "Gaseosas, aguas y jugos", maxLength = 150)
        @Size(max = 150) String descripcion
) {
}
