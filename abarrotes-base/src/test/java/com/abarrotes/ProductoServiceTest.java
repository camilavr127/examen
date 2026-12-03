package com.abarrotes;

import com.abarrotes.excepcion.RecursoNoEncontradoException;
import com.abarrotes.excepcion.ReglaNegocioException;
import com.abarrotes.modelo.Categoria;
import com.abarrotes.modelo.Producto;
import com.abarrotes.repositorio.CategoriaRepository;
import com.abarrotes.repositorio.ProductoRepository;
import com.abarrotes.servicio.ProductoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @Mock
    private CategoriaRepository categoriaRepository;

    @InjectMocks
    private ProductoService productoService;

    private Categoria categoriaDePrueba() {
        return new Categoria("Bebidas", "Gaseosas, aguas y jugos");
    }

    @Test
    void debeRegistrarUnProductoValido() {
        when(categoriaRepository.findById(1L)).thenReturn(Optional.of(categoriaDePrueba()));
        when(productoRepository.save(any(Producto.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Producto resultado = productoService.registrar(
                "Gaseosa personal 500 ml", new BigDecimal("2.50"), 50, 1L);

        ArgumentCaptor<Producto> captor = ArgumentCaptor.forClass(Producto.class);
        verify(productoRepository).save(captor.capture());
        assertThat(captor.getValue().getNombre()).isEqualTo("Gaseosa personal 500 ml");
        assertThat(captor.getValue().getPrecio()).isEqualByComparingTo("2.50");
        assertThat(captor.getValue().getStock()).isEqualTo(50);
        assertThat(resultado.getCategoria().getNombre()).isEqualTo("Bebidas");
    }

    @Test
    void debeRechazarElRegistroCuandoLaCategoriaNoExiste() {
        when(categoriaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productoService.registrar(
                "Gaseosa", new BigDecimal("2.50"), 10, 99L))
                .isInstanceOf(RecursoNoEncontradoException.class)
                .hasMessage("No existe una categoría con el ID 99.");

        verify(productoRepository, never()).save(any(Producto.class));
    }

    @Test
    void debeRechazarUnPrecioIgualOMenorQueCero() {
        when(categoriaRepository.findById(1L)).thenReturn(Optional.of(categoriaDePrueba()));

        assertThatThrownBy(() -> productoService.registrar(
                "Gaseosa", BigDecimal.ZERO, 10, 1L))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessage("El precio debe ser mayor que cero.");

        assertThatThrownBy(() -> productoService.registrar(
                "Gaseosa", new BigDecimal("-1.00"), 10, 1L))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessage("El precio debe ser mayor que cero.");

        verify(productoRepository, never()).save(any(Producto.class));
    }

    @Test
    void debeRechazarUnStockNegativo() {
        when(categoriaRepository.findById(1L)).thenReturn(Optional.of(categoriaDePrueba()));

        assertThatThrownBy(() -> productoService.registrar(
                "Gaseosa", new BigDecimal("2.50"), -5, 1L))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessage("El stock no puede ser negativo.");

        verify(productoRepository, never()).save(any(Producto.class));
    }
}
