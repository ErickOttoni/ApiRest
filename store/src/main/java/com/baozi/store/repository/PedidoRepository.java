package com.baozi.store.repository;

import com.baozi.store.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório de Pedido.
 *
 * Herda todos os métodos CRUD do JpaRepository.
 */
@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
