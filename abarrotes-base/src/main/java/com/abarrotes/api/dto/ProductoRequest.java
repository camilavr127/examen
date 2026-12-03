package com.abarrotes.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

@Schema(description = "Datos de entrada para registrar o actualizar un producto")
public record ProductoRequest(
        @Schema(description = "Nombre del producto", example = "Gaseosa personal 500 ml", maxLength = 100)
        @NotBlank @Size(max = 100) String nombre,
        @Schema(description = "Precio unitario; debe ser mayor que cero", example = "2.50")
        @NotNull @Positive @Digits(integer = 8, fraction = 2) BigDecimal precio,
        @Schema(description = "Unidades disponibles; no puede ser negativo", example = "50", minimum = "0")
        @NotNull @Min(0) Integer stock,
        @Schema(description = "ID de la categoría a la que pertenece el producto", example = "1")
        @NotNull Long categoriaId
) {
}
