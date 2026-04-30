package org.example.service;

import org.example.model.Producto;
import org.example.repository.ProductoRepository;
import org.example.service.impl.ProductoServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoServiceImplTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoServiceImpl productoService;

    private Producto producto;

    @BeforeEach
    void setUp() {
        producto = Producto.builder()
                .id(1L)
                .nombre("Laptop Pro")
                .descripcion("16GB RAM")
                .precio(1299.99)
                .stock(10)
                .build();
    }

    @Test
    void listarTodos_deberiaRetornarLista() {
        when(productoRepository.findAll()).thenReturn(List.of(producto));

        List<Producto> result = productoService.listarTodos();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getNombre()).isEqualTo("Laptop Pro");
    }

    @Test
    void buscarPorId_cuandoExiste_deberiaRetornarProducto() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));

        Producto result = productoService.buscarPorId(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getNombre()).isEqualTo("Laptop Pro");
    }

    @Test
    void buscarPorId_cuandoNoExiste_deberiaLanzarExcepcion() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productoService.buscarPorId(99L))
                .isInstanceOf(NoSuchElementException.class)
                .hasMessageContaining("99");
    }

    @Test
    void crear_deberiaGuardarYRetornarProducto() {
        when(productoRepository.save(producto)).thenReturn(producto);

        Producto result = productoService.crear(producto);

        assertThat(result.getNombre()).isEqualTo("Laptop Pro");
        verify(productoRepository).save(producto);
    }

    @Test
    void actualizar_cuandoExiste_deberiaActualizarCampos() {
        Producto datos = Producto.builder()
                .nombre("Laptop Ultra")
                .descripcion("32GB RAM")
                .precio(1999.99)
                .stock(5)
                .build();

        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));
        when(productoRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Producto result = productoService.actualizar(1L, datos);

        assertThat(result.getNombre()).isEqualTo("Laptop Ultra");
        assertThat(result.getPrecio()).isEqualTo(1999.99);
        verify(productoRepository).save(any());
    }

    @Test
    void actualizar_cuandoNoExiste_deberiaLanzarExcepcion() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productoService.actualizar(99L, producto))
                .isInstanceOf(NoSuchElementException.class);
    }

    @Test
    void eliminar_cuandoExiste_deberiaEliminar() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));

        productoService.eliminar(1L);

        verify(productoRepository).deleteById(1L);
    }

    @Test
    void eliminar_cuandoNoExiste_deberiaLanzarExcepcion() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productoService.eliminar(99L))
                .isInstanceOf(NoSuchElementException.class);

        verify(productoRepository, never()).deleteById(any());
    }
}
