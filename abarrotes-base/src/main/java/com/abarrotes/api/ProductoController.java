package com.abarrotes.api;

import com.abarrotes.api.dto.ErrorResponse;
import com.abarrotes.api.dto.ProductoRequest;
import com.abarrotes.api.dto.ProductoResponse;
import com.abarrotes.modelo.Producto;
import com.abarrotes.servicio.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
@Tag(name = "Productos", description = "Gestión del inventario de productos de la bodega")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @PostMapping
    @Operation(summary = "Registrar un producto",
            description = "Crea un producto asociado a una categoría existente. "
                    + "El precio debe ser mayor que cero y el stock no puede ser negativo.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Producto registrado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "La categoría indicada no existe",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Se incumple una regla del negocio",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<ProductoResponse> registrar(@Valid @RequestBody ProductoRequest request) {
        Producto producto = productoService.registrar(
                request.nombre(), request.precio(), request.stock(), request.categoriaId());
        return ResponseEntity.created(URI.create("/api/productos/" + producto.getId()))
                .body(ProductoResponse.desdeEntidad(producto));
    }

    @GetMapping
    @Operation(summary = "Listar productos", description = "Devuelve todos los productos registrados.")
    @ApiResponse(responseCode = "200", description = "Listado de productos")
    public List<ProductoResponse> listar() {
        return productoService.listar().stream()
                .map(ProductoResponse::desdeEntidad)
                .toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar un producto")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto encontrado"),
            @ApiResponse(responseCode = "400", description = "ID con formato incorrecto",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "El producto no existe",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ProductoResponse buscarPorId(
            @Parameter(description = "ID del producto", example = "1") @PathVariable Long id) {
        return ProductoResponse.desdeEntidad(productoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un producto")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto actualizado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "El producto o la categoría no existen",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Se incumple una regla del negocio",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ProductoResponse actualizar(
            @Parameter(description = "ID del producto", example = "1") @PathVariable Long id,
            @Valid @RequestBody ProductoRequest request) {
        return ProductoResponse.desdeEntidad(productoService.actualizar(
                id, request.nombre(), request.precio(), request.stock(), request.categoriaId()));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un producto")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Producto eliminado"),
            @ApiResponse(responseCode = "404", description = "El producto no existe",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID del producto", example = "1") @PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
