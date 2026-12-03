package com.abarrotes.servicio;

import com.abarrotes.excepcion.RecursoNoEncontradoException;
import com.abarrotes.excepcion.ReglaNegocioException;
import com.abarrotes.modelo.Categoria;
import com.abarrotes.modelo.Producto;
import com.abarrotes.repositorio.CategoriaRepository;
import com.abarrotes.repositorio.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoService(ProductoRepository productoRepository,
                           CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional
    public Producto registrar(String nombre, BigDecimal precio, Integer stock, Long categoriaId) {
        Categoria categoria = buscarCategoria(categoriaId);
        validarPrecioYStock(precio, stock);
        return productoRepository.save(new Producto(nombre, precio, stock, categoria));
    }

    @Transactional(readOnly = true)
    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Producto> listarPorCategoria(Long categoriaId) {
        buscarCategoria(categoriaId);
        return productoRepository.findByCategoriaId(categoriaId);
    }

    @Transactional(readOnly = true)
    public Producto buscarPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe un producto con el ID " + id + "."));
    }

    @Transactional
    public Producto actualizar(Long id, String nombre, BigDecimal precio,
                               Integer stock, Long categoriaId) {
        Producto producto = buscarPorId(id);
        Categoria categoria = buscarCategoria(categoriaId);
        validarPrecioYStock(precio, stock);
        producto.setNombre(nombre);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setCategoria(categoria);
        return productoRepository.save(producto);
    }

    @Transactional
    public void eliminar(Long id) {
        Producto producto = buscarPorId(id);
        productoRepository.delete(producto);
    }

    private Categoria buscarCategoria(Long categoriaId) {
        return categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe una categoría con el ID " + categoriaId + "."));
    }

    private void validarPrecioYStock(BigDecimal precio, Integer stock) {
        if (precio == null || precio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ReglaNegocioException("El precio debe ser mayor que cero.");
        }
        if (stock == null || stock < 0) {
            throw new ReglaNegocioException("El stock no puede ser negativo.");
        }
    }
}
