package com.baozi.store.service;

import com.baozi.store.model.Produto;
import com.baozi.store.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Camada de Serviço para Produto.
 *
 * O Controller recebe a requisição HTTP e delega ao Service.
 * O Service usa o Repository para acessar o banco de dados.
 *
 * @Service → marca a classe como componente de serviço do Spring (Bean gerenciado).
 */
@Service
public class ProdutoService {

    /**
     * O Spring injeta automaticamente o repositório aqui (Injeção de Dependência).
     * Usei injeção via construtor.
     */
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    /**
     * Salva um novo produto no banco de dados.
     * O método save() do JpaRepository insere se o ID for nulo,
     * ou atualiza se o ID já existir.
     */
    public Produto salvar(Produto produto) {
        return produtoRepository.save(produto);
    }

    /**
     * Busca um produto pelo ID.
     * Retorna Optional<Produto> — pode ser vazio se não encontrado.
     * O Controller decide o que fazer quando não encontra (retornar 404).
     */
    public Optional<Produto> buscarPorId(Long id) {
        return produtoRepository.findById(id);
    }

    /**
     * Lista todos os produtos cadastrados.
     */
    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    /**
     * Remove um produto pelo ID.
     * Antes de deletar, verifica se o produto existe — evita erros silenciosos.
     *
     * @return true se deletado com sucesso, false se não encontrado
     */
    public boolean deletar(Long id) {
        if (produtoRepository.existsById(id)) {
            produtoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
