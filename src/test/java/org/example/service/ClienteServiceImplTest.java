package org.example.service;

import org.example.model.Cliente;
import org.example.repository.ClienteRepository;
import org.example.service.impl.ClienteServiceImpl;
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
class ClienteServiceImplTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteServiceImpl clienteService;

    private Cliente cliente;

    @BeforeEach
    void setUp() {
        cliente = Cliente.builder()
                .id(1L)
                .nombre("Ana")
                .apellido("García")
                .email("ana.garcia@email.com")
                .telefono("3001234567")
                .build();
    }

    @Test
    void listarTodos_deberiaRetornarLista() {
        when(clienteRepository.findAll()).thenReturn(List.of(cliente));

        List<Cliente> result = clienteService.listarTodos();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getEmail()).isEqualTo("ana.garcia@email.com");
    }

    @Test
    void buscarPorId_cuandoExiste_deberiaRetornarCliente() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));

        Cliente result = clienteService.buscarPorId(1L);

        assertThat(result.getNombre()).isEqualTo("Ana");
    }

    @Test
    void buscarPorId_cuandoNoExiste_deberiaLanzarExcepcion() {
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> clienteService.buscarPorId(99L))
                .isInstanceOf(NoSuchElementException.class)
                .hasMessageContaining("99");
    }

    @Test
    void crear_deberiaGuardarYRetornarCliente() {
        when(clienteRepository.save(cliente)).thenReturn(cliente);

        Cliente result = clienteService.crear(cliente);

        assertThat(result.getEmail()).isEqualTo("ana.garcia@email.com");
        verify(clienteRepository).save(cliente);
    }

    @Test
    void actualizar_cuandoExiste_deberiaActualizarCampos() {
        Cliente datos = Cliente.builder()
                .nombre("Ana María")
                .apellido("García López")
                .email("anamaria@email.com")
                .telefono("3009999999")
                .build();

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        when(clienteRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Cliente result = clienteService.actualizar(1L, datos);

        assertThat(result.getNombre()).isEqualTo("Ana María");
        assertThat(result.getEmail()).isEqualTo("anamaria@email.com");
    }

    @Test
    void actualizar_cuandoNoExiste_deberiaLanzarExcepcion() {
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> clienteService.actualizar(99L, cliente))
                .isInstanceOf(NoSuchElementException.class);
    }

    @Test
    void eliminar_cuandoExiste_deberiaEliminar() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));

        clienteService.eliminar(1L);

        verify(clienteRepository).deleteById(1L);
    }

    @Test
    void eliminar_cuandoNoExiste_deberiaLanzarExcepcion() {
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> clienteService.eliminar(99L))
                .isInstanceOf(NoSuchElementException.class);

        verify(clienteRepository, never()).deleteById(any());
    }
}
