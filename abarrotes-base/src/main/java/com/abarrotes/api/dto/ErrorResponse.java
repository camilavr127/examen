package com.abarrotes.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

@Schema(description = "Respuesta uniforme de error de la API")
public record ErrorResponse(
        @Schema(description = "Fecha y hora en que ocurrió el error", example = "2026-12-02T22:04:00")
        LocalDateTime fechaHora,
        @Schema(description = "Código de estado HTTP", example = "404")
        int estado,
        @Schema(description = "Descripción del estado HTTP", example = "Not Found")
        String error,
        @Schema(description = "Mensaje explicativo del error", example = "No existe un producto con el ID 99.")
        String mensaje
) {
}
