package dev.juaovictor0101.mspedidos.repository;

import dev.juaovictor0101.mspedidos.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
