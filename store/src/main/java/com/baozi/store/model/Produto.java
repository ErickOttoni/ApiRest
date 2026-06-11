package com.baozi.store.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

/**
 * Entidade Produto — representa o pãozinho chinês vendido na Baozi Store.
 *
 * @Entity   → informa ao JPA que esta classe é mapeada para uma tabela no banco.
 * @Table    → define o nome da tabela no banco de dados.
 */
@Entity
@Table(name = "produtos")
public class Produto {

    /**
     * @Id         → define o campo como chave primária.
     * @GeneratedValue → o banco gera o valor automaticamente (auto-incremento).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * @NotBlank → o nome não pode ser nulo nem vazio (inclui espaços em branco).
     * @Column   → define o nome da coluna e que não pode ser nula no banco.
     */
    @NotBlank(message = "O nome do produto é obrigatório")
    @Column(nullable = false)
    private String nome;

    /**
     * @NotNull      → o preço não pode ser nulo.
     * @DecimalMin   → o preço mínimo é 0.01 (não pode ser zero ou negativo).
     * @Column       → coluna obrigatória no banco, com precisão decimal.
     */
    @NotNull(message = "O preço é obrigatório")
    @DecimalMin(value = "0.01", message = "O preço deve ser maior que zero")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;

    /**
     * Indica se o produto está disponível em estoque.
     * Boolean → true = tem estoque, false = sem estoque.
     */
    @NotNull(message = "O status de estoque é obrigatório")
    @Column(nullable = false)
    private Boolean estoque;

    // =========================================================
    // Construtores
    // =========================================================

    /** Construtor padrão — obrigatório para o JPA. */
    public Produto() {}

    public Produto(String nome, BigDecimal preco, Boolean estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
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

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public Boolean getEstoque() {
        return estoque;
    }

    public void setEstoque(Boolean estoque) {
        this.estoque = estoque;
    }

    @Override
    public String toString() {
        return "Produto{id=" + id + ", nome='" + nome + "', preco=" + preco + ", estoque=" + estoque + "}";
    }
}
