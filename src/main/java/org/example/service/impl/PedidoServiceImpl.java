package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.model.Pedido;
import org.example.repository.ClienteRepository;
import org.example.repository.PedidoRepository;
import org.example.repository.ProductoRepository;
import org.example.service.PedidoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;

    @Override
    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    @Override
    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Pedido no encontrado con id: " + id));
    }

    @Override
    public List<Pedido> listarPorCliente(Long clienteId) {
        return pedidoRepository.findByClienteId(clienteId);
    }

    @Override
    public Pedido crear(Long clienteId, Long productoId, Integer cantidad) {
        var cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new NoSuchElementException("Cliente no encontrado con id: " + clienteId));
        var producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new NoSuchElementException("Producto no encontrado con id: " + productoId));

        Pedido pedido = Pedido.builder()
                .cliente(cliente)
                .producto(producto)
                .cantidad(cantidad)
                .build();

        return pedidoRepository.save(pedido);
    }

    @Override
    public void eliminar(Long id) {
        buscarPorId(id);
        pedidoRepository.deleteById(id);
    }
}
