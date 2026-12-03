package com.abarrotes;

import com.abarrotes.excepcion.ReglaNegocioException;
import com.abarrotes.modelo.Categoria;
import com.abarrotes.repositorio.CategoriaRepository;
import com.abarrotes.repositorio.ProductoRepository;
import com.abarrotes.servicio.CategoriaService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategoriaServiceTest {

    @Mock
    private CategoriaRepository categoriaRepository;

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private CategoriaService categoriaService;

    @Test
    void debeRegistrarUnaCategoriaCuandoElNombreNoExiste() {
        when(categoriaRepository.existsByNombreIgnoreCase("Bebidas")).thenReturn(false);
        when(categoriaRepository.save(any(Categoria.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Categoria resultado = categoriaService.registrar("Bebidas", "Gaseosas, aguas y jugos");

        ArgumentCaptor<Categoria> captor = ArgumentCaptor.forClass(Categoria.class);
        verify(categoriaRepository).save(captor.capture());
        assertThat(captor.getValue().getNombre()).isEqualTo("Bebidas");
        assertThat(captor.getValue().getDescripcion()).isEqualTo("Gaseosas, aguas y jugos");
        assertThat(resultado.getNombre()).isEqualTo("Bebidas");
    }

    @Test
    void debeRechazarElRegistroCuandoElNombreEstaDuplicado() {
        when(categoriaRepository.existsByNombreIgnoreCase("Bebidas")).thenReturn(true);

        assertThatThrownBy(() -> categoriaService.registrar("Bebidas", "Otra descripción"))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessage("Ya existe una categoría con ese nombre.");

        verify(categoriaRepository, never()).save(any(Categoria.class));
    }

    @Test
    void debeRechazarLaEliminacionCuandoLaCategoriaTieneProductos() {
        Categoria categoria = new Categoria("Lácteos", "Leche, yogur y quesos");
        when(categoriaRepository.findById(1L)).thenReturn(Optional.of(categoria));
        when(productoRepository.existsByCategoriaId(1L)).thenReturn(true);

        assertThatThrownBy(() -> categoriaService.eliminar(1L))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessageContaining("tiene productos registrados");

        verify(categoriaRepository, never()).delete(any(Categoria.class));
    }
}
