package com.baozi.store.repository;

import com.baozi.store.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório de Produto.
 *
 * JpaRepository<Produto, Long> fornece automaticamente os métodos:
 *   - save(entity), findById(id), findAll(), deleteById(id), etc... 
 *        
 * @Repository → marca a interface como componente de persistência do Spring.
 */
@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
