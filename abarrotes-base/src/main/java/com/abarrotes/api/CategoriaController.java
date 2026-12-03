package com.abarrotes.api;

import com.abarrotes.api.dto.CategoriaRequest;
import com.abarrotes.api.dto.CategoriaResponse;
import com.abarrotes.api.dto.ErrorResponse;
import com.abarrotes.api.dto.ProductoResponse;
import com.abarrotes.modelo.Categoria;
import com.abarrotes.servicio.CategoriaService;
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
@RequestMapping("/api/categorias")
@CrossOrigin(origins = "*")
@Tag(name = "Categorías", description = "Gestión de las categorías de productos de la bodega")
public class CategoriaController {

    private final CategoriaService categoriaService;
    private final ProductoService productoService;

    public CategoriaController(CategoriaService categoriaService,
                               ProductoService productoService) {
        this.categoriaService = categoriaService;
        this.productoService = productoService;
    }

    @PostMapping
    @Operation(summary = "Registrar una categoría",
            description = "Crea una categoría nueva. El nombre no puede repetirse.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Categoría registrada"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Ya existe una categoría con ese nombre",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<CategoriaResponse> registrar(@Valid @RequestBody CategoriaRequest request) {
        Categoria categoria = categoriaService.registrar(request.nombre(), request.descripcion());
        return ResponseEntity.created(URI.create("/api/categorias/" + categoria.getId()))
                .body(CategoriaResponse.desdeEntidad(categoria));
    }

    @GetMapping
    @Operation(summary = "Listar categorías", description = "Devuelve todas las categorías registradas.")
    @ApiResponse(responseCode = "200", description = "Listado de categorías")
    public List<CategoriaResponse> listar() {
        return categoriaService.listar().stream()
                .map(CategoriaResponse::desdeEntidad)
                .toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar una categoría")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Categoría encontrada"),
            @ApiResponse(responseCode = "400", description = "ID con formato incorrecto",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "La categoría no existe",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public CategoriaResponse buscarPorId(
            @Parameter(description = "ID de la categoría", example = "1") @PathVariable Long id) {
        return CategoriaResponse.desdeEntidad(categoriaService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar una categoría")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Categoría actualizada"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "La categoría no existe",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Otra categoría ya utiliza ese nombre",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public CategoriaResponse actualizar(
            @Parameter(description = "ID de la categoría", example = "1") @PathVariable Long id,
            @Valid @RequestBody CategoriaRequest request) {
        return CategoriaResponse.desdeEntidad(
                categoriaService.actualizar(id, request.nombre(), request.descripcion()));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una categoría",
            description = "Solo se pueden eliminar categorías que no tengan productos registrados.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Categoría eliminada"),
            @ApiResponse(responseCode = "404", description = "La categoría no existe",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "La categoría tiene productos registrados",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID de la categoría", example = "1") @PathVariable Long id) {
        categoriaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/productos")
    @Operation(summary = "Listar productos de una categoría")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Productos de la categoría"),
            @ApiResponse(responseCode = "404", description = "La categoría no existe",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public List<ProductoResponse> listarProductos(
            @Parameter(description = "ID de la categoría", example = "1") @PathVariable Long id) {
        return productoService.listarPorCategoria(id).stream()
                .map(ProductoResponse::desdeEntidad)
                .toList();
    }
}
