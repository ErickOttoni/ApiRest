package com.baozi.store.controller;

import com.baozi.store.model.Produto;
import com.baozi.store.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST para Produto.
 * @RestController → combina @Controller + @ResponseBody.
 *   Significa que todos os métodos retornam diretamente o corpo da resposta HTTP
 *   (serializado como JSON pelo Jackson automaticamente).
 *
 * @RequestMapping → define o caminho base para todos os endpoints desta classe.
 *   Todos os endpoints de produto começam com /produtos.
 */
@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    // =================================================================
    // POST /produtos
    // Cria um novo produto
    // =================================================================

    /**
     * @PostMapping   → mapeia requisições HTTP POST para este método.
     * @RequestBody   → o Spring lê o JSON do corpo da requisição e converte
     *                  automaticamente para o objeto Produto.
     * @Valid         → aciona as validações definidas na entidade (@NotBlank, etc.)
     */
    @PostMapping
    public ResponseEntity<Produto> criar(@Valid @RequestBody Produto produto) {
        Produto salvo = produtoService.salvar(produto);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    // =================================================================
    // GET /produtos/{id}
    // Busca um produto por ID
    // =================================================================

    /**
     * @GetMapping("/{id}") → mapeia GET /produtos/{id}
     * @PathVariable        → extrai o valor {id} da URL e injeta no parâmetro.
     *
     * Se encontrado → retorna 200 OK com o produto no corpo.
     * Se não encontrado → retorna 404 Not Found.
     *
     * map() → se o Optional tiver valor, aplica a função e retorna 200.
     * orElse() → se o Optional estiver vazio, retorna 404.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        return produtoService.buscarPorId(id)
                .map(produto -> ResponseEntity.ok(produto))
                .orElse(ResponseEntity.notFound().build());
    }

    // =================================================================
    // GET /produtos
    // Lista todos os produtos
    // =================================================================

    /**
     * Retorna 200 OK com a lista de todos os produtos.
     * Se não houver produtos, retorna uma lista vazia [].
     */
    @GetMapping
    public ResponseEntity<List<Produto>> listarTodos() {
        List<Produto> produtos = produtoService.listarTodos();
        return ResponseEntity.ok(produtos);
    }

    // =================================================================
    // DELETE /produtos/{id}
    // Remove um produto por ID
    // =================================================================

    /**
     * @DeleteMapping("/{id}") → mapeia DELETE /produtos/{id}
     *
     * Se deletado com sucesso → retorna 204 No Content (sem corpo na resposta).
     * 204 é o padrão REST para deleção bem-sucedida.
     *
     * Se não encontrado → retorna 404 Not Found.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean deletado = produtoService.deletar(id);
        if (deletado) {
            return ResponseEntity.noContent().build(); // 204
        }
        return ResponseEntity.notFound().build(); // 404
    }
}
