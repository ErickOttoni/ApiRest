package com.baozi.store.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * Entidade Pedido — representa a compra de um produto por um cliente.
 *
 * Um pedido registra:
 *   - qual cliente comprou (clienteId)
 *   - qual produto foi comprado (produtoId)
 *   - a quantidade adquirida
 */
@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * ID do cliente que realizou o pedido.
     *
     * Optei por armazenar apenas o ID (chave estrangeira simples) em vez de
     * usar @ManyToOne.
     */
    @NotNull(message = "O ID do cliente é obrigatório")
    @Column(nullable = false)
    private Long clienteId;

    /**
     * ID do produto comprado neste pedido.
     */
    @NotNull(message = "O ID do produto é obrigatório")
    @Column(nullable = false)
    private Long produtoId;

    /**
     * Quantidade de unidades compradas.
     *
     * @Min(1) → deve ser pelo menos 1 unidade.
     */
    @NotNull(message = "A quantidade é obrigatória")
    @Min(value = 1, message = "A quantidade deve ser de pelo menos 1")
    @Column(nullable = false)
    private Integer quantidade;

    // =========================================================
    // Construtores
    // =========================================================

    public Pedido() {}

    public Pedido(Long clienteId, Long produtoId, Integer quantidade) {
        this.clienteId = clienteId;
        this.produtoId = produtoId;
        this.quantidade = quantidade;
    }

    // =========================================================
    // Getters e Setters
    // =========================================================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public String toString() {
        return "Pedido{id=" + id + ", clienteId=" + clienteId +
               ", produtoId=" + produtoId + ", quantidade=" + quantidade + "}";
    }
}
