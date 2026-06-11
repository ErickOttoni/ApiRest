package com.baozi.store.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

/**
 * Entidade Cliente — representa um cliente cadastrado na Baozi Store.
 */
@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nome completo do cliente.
     * Não pode ser nulo nem em branco.
     */
    @NotBlank(message = "O nome do cliente é obrigatório")
    @Column(nullable = false)
    private String nome;

    /**
     * Data em que o cliente se cadastrou na Baozi Store.
     *
     * LocalDate → armazena apenas a data (sem horário), ideal para "membro desde".
     * @NotNull  → a data é obrigatória.
     * @PastOrPresent → não permite datas futuras.
     */
    @NotNull(message = "A data de cadastro é obrigatória")
    @PastOrPresent(message = "A data de cadastro não pode ser no futuro")
    @Column(nullable = false)
    private LocalDate clienteDesde;

    // =========================================================
    // Construtores
    // =========================================================

    public Cliente() {}

    public Cliente(String nome, LocalDate clienteDesde) {
        this.nome = nome;
        this.clienteDesde = clienteDesde;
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

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getClienteDesde() {
        return clienteDesde;
    }

    public void setClienteDesde(LocalDate clienteDesde) {
        this.clienteDesde = clienteDesde;
    }

    @Override
    public String toString() {
        return "Cliente{id=" + id + ", nome='" + nome + "', clienteDesde=" + clienteDesde + "}";
    }
}
