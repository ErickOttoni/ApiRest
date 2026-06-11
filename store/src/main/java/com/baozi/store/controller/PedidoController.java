package com.baozi.store.controller;

import com.baozi.store.model.Pedido;
import com.baozi.store.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST para Pedido.
 *
 * Expõe os endpoints para registro e consulta de pedidos.
 */
@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // =================================================================
    // POST /pedidos — Registrar um novo pedido
    // =================================================================

    /**
     * Cria um novo pedido.
     *
     * O PedidoService valida se cliente e produto existem.
     * Se não existirem, lança IllegalArgumentException → retornamos 400.
     *
     * try/catch aqui no Controller é adequado para tratar erros de negócio
     * e retornar uma resposta HTTP apropriada.
     */
    @PostMapping
    public ResponseEntity<?> criar(@Valid @RequestBody Pedido pedido) {
        try {
            Pedido salvo = pedidoService.salvar(pedido);
            return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
        } catch (IllegalArgumentException e) {
            // Retorna 400 Bad Request com a mensagem de erro no corpo
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // =================================================================
    // GET /pedidos/{id} — Buscar pedido por ID
    // =================================================================

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id) {
        return pedidoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // =================================================================
    // GET /pedidos — Listar todos os pedidos
    // =================================================================

    @GetMapping
    public ResponseEntity<List<Pedido>> listarTodos() {
        List<Pedido> pedidos = pedidoService.listarTodos();
        return ResponseEntity.ok(pedidos);
    }

    // =================================================================
    // DELETE /pedidos/{id} — Remover pedido por ID
    // =================================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean deletado = pedidoService.deletar(id);
        if (deletado) {
            return ResponseEntity.noContent().build(); // 204
        }
        return ResponseEntity.notFound().build(); // 404
    }
}
