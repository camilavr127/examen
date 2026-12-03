package com.abarrotes.api.dto;

import com.abarrotes.modelo.Producto;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Schema(description = "Producto devuelto por la API")
public record ProductoResponse(
        @Schema(description = "Identificador del producto", example = "1") Long id,
        @Schema(description = "Nombre del producto", example = "Gaseosa personal 500 ml") String nombre,
        @Schema(description = "Precio unitario", example = "2.50") BigDecimal precio,
        @Schema(description = "Unidades disponibles", example = "50") Integer stock,
        @Schema(description = "ID de la categoría", example = "1") Long categoriaId,
        @Schema(description = "Nombre de la categoría", example = "Bebidas") String categoriaNombre
) {
    public static ProductoResponse desdeEntidad(Producto producto) {
        return new ProductoResponse(
                producto.getId(), producto.getNombre(), producto.getPrecio(),
                producto.getStock(), producto.getCategoria().getId(),
                producto.getCategoria().getNombre());
    }
}
