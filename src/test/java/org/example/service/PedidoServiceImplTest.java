package org.example.service;

import org.example.model.Cliente;
import org.example.model.Pedido;
import org.example.model.Producto;
import org.example.repository.ClienteRepository;
import org.example.repository.PedidoRepository;
import org.example.repository.ProductoRepository;
import org.example.service.impl.PedidoServiceImpl;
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
class PedidoServiceImplTest {

    @Mock
    private PedidoRepository pedidoRepository;

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private PedidoServiceImpl pedidoService;

    private Cliente cliente;
    private Producto producto;
    private Pedido pedido;

    @BeforeEach
    void setUp() {
        cliente = Cliente.builder().id(1L).nombre("Ana").apellido("García").email("ana@email.com").build();
        producto = Producto.builder().id(1L).nombre("Laptop Pro").precio(1299.99).stock(10).build();
        pedido = Pedido.builder().id(1L).cliente(cliente).producto(producto).cantidad(2).build();
    }

    @Test
    void listarTodos_deberiaRetornarLista() {
        when(pedidoRepository.findAll()).thenReturn(List.of(pedido));

        List<Pedido> result = pedidoService.listarTodos();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getCantidad()).isEqualTo(2);
    }

    @Test
    void buscarPorId_cuandoExiste_deberiaRetornarPedido() {
        when(pedidoRepository.findById(1L)).thenReturn(Optional.of(pedido));

        Pedido result = pedidoService.buscarPorId(1L);

        assertThat(result.getId()).isEqualTo(1L);
    }

    @Test
    void buscarPorId_cuandoNoExiste_deberiaLanzarExcepcion() {
        when(pedidoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> pedidoService.buscarPorId(99L))
                .isInstanceOf(NoSuchElementException.class)
                .hasMessageContaining("99");
    }

    @Test
    void listarPorCliente_deberiaRetornarPedidosDelCliente() {
        when(pedidoRepository.findByClienteId(1L)).thenReturn(List.of(pedido));

        List<Pedido> result = pedidoService.listarPorCliente(1L);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getCliente().getId()).isEqualTo(1L);
    }

    @Test
    void crear_cuandoClienteYProductoExisten_deberiaCrearPedido() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));
        when(pedidoRepository.save(any())).thenReturn(pedido);

        Pedido result = pedidoService.crear(1L, 1L, 2);

        assertThat(result.getCantidad()).isEqualTo(2);
        assertThat(result.getCliente().getNombre()).isEqualTo("Ana");
        verify(pedidoRepository).save(any());
    }

    @Test
    void crear_cuandoClienteNoExiste_deberiaLanzarExcepcion() {
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> pedidoService.crear(99L, 1L, 1))
                .isInstanceOf(NoSuchElementException.class)
                .hasMessageContaining("99");
    }

    @Test
    void crear_cuandoProductoNoExiste_deberiaLanzarExcepcion() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> pedidoService.crear(1L, 99L, 1))
                .isInstanceOf(NoSuchElementException.class)
                .hasMessageContaining("99");
    }

    @Test
    void eliminar_cuandoExiste_deberiaEliminar() {
        when(pedidoRepository.findById(1L)).thenReturn(Optional.of(pedido));

        pedidoService.eliminar(1L);

        verify(pedidoRepository).deleteById(1L);
    }

    @Test
    void eliminar_cuandoNoExiste_deberiaLanzarExcepcion() {
        when(pedidoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> pedidoService.eliminar(99L))
                .isInstanceOf(NoSuchElementException.class);

        verify(pedidoRepository, never()).deleteById(any());
    }
}
