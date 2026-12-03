package com.abarrotes.api.dto;

import com.abarrotes.modelo.Categoria;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Categoría devuelta por la API")
public record CategoriaResponse(
        @Schema(description = "Identificador de la categoría", example = "1") Long id,
        @Schema(description = "Nombre de la categoría", example = "Bebidas") String nombre,
        @Schema(description = "Descripción de la categoría", example = "Gaseosas, aguas y jugos") String descripcion
) {
    public static CategoriaResponse desdeEntidad(Categoria categoria) {
        return new CategoriaResponse(
                categoria.getId(), categoria.getNombre(), categoria.getDescripcion());
    }
}
