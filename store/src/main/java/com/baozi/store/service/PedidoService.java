package com.baozi.store.service;

import com.baozi.store.model.Pedido;
import com.baozi.store.repository.ClienteRepository;
import com.baozi.store.repository.PedidoRepository;
import com.baozi.store.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Camada de Serviço para Pedido.
 *
 * Além do CRUD básico, este Service também valida se o cliente e o produto
 * informados no pedido realmente existem no banco — isso é lógica de negócio,
 * e por isso fica no Service (não no Controller).
 */
@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    /**
     * Injeção de dependência via construtor.
     * O Spring injeta automaticamente os três repositórios necessários.
     */
    public PedidoService(PedidoRepository pedidoRepository,
                         ClienteRepository clienteRepository,
                         ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    /**
     * Registra um novo pedido.
     *
     * Antes de salvar, valida se o clienteId e o produtoId existem.
     * Se algum não existir, lança uma exceção com mensagem clara.
     *
     * IllegalArgumentException → será capturada no Controller e retornará HTTP 400.
     */
    public Pedido salvar(Pedido pedido) {
        // Valida se o cliente existe
        if (!clienteRepository.existsById(pedido.getClienteId())) {
            throw new IllegalArgumentException(
                "Cliente com ID " + pedido.getClienteId() + " não encontrado."
            );
        }

        // Valida se o produto existe
        if (!produtoRepository.existsById(pedido.getProdutoId())) {
            throw new IllegalArgumentException(
                "Produto com ID " + pedido.getProdutoId() + " não encontrado."
            );
        }

        return pedidoRepository.save(pedido);
    }

    /** Busca um pedido pelo ID. */
    public Optional<Pedido> buscarPorId(Long id) {
        return pedidoRepository.findById(id);
    }

    /** Lista todos os pedidos registrados. */
    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    /**
     * Remove um pedido pelo ID.
     * @return true se removido com sucesso, false se não encontrado.
     */
    public boolean deletar(Long id) {
        if (pedidoRepository.existsById(id)) {
            pedidoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
