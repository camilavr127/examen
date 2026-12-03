package com.abarrotes.config;

import com.abarrotes.modelo.Categoria;
import com.abarrotes.modelo.Producto;
import com.abarrotes.repositorio.CategoriaRepository;
import com.abarrotes.repositorio.ProductoRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

/**
 * Carga datos de ejemplo para probar la API durante el examen.
 */
@Component
public class DataInitializer implements ApplicationRunner {

    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;

    public DataInitializer(CategoriaRepository categoriaRepository,
                           ProductoRepository productoRepository) {
        this.categoriaRepository = categoriaRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (categoriaRepository.count() > 0) {
            return;
        }
        Categoria bebidas = categoriaRepository.save(
                new Categoria("Bebidas", "Gaseosas, aguas y jugos"));
        Categoria lacteos = categoriaRepository.save(
                new Categoria("Lácteos", "Leche, yogur y quesos"));
        Categoria limpieza = categoriaRepository.save(
                new Categoria("Limpieza", "Productos de limpieza del hogar"));

        productoRepository.save(new Producto(
                "Gaseosa personal 500 ml", new BigDecimal("2.50"), 50, bebidas));
        productoRepository.save(new Producto(
                "Leche entera 1 L", new BigDecimal("4.20"), 30, lacteos));
        productoRepository.save(new Producto(
                "Detergente 500 g", new BigDecimal("8.90"), 20, limpieza));
    }
}
