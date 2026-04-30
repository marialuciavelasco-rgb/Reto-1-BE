package org.example.service;

import org.example.model.Pedido;

import java.util.List;

public interface PedidoService {
    List<Pedido> listarTodos();
    Pedido buscarPorId(Long id);
    List<Pedido> listarPorCliente(Long clienteId);
    Pedido crear(Long clienteId, Long productoId, Integer cantidad);
    void eliminar(Long id);
}
