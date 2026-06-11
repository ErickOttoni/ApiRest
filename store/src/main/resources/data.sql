-- =================================================
-- Dados iniciais para testes da Baozi Store API
-- Executado automaticamente pelo Spring Boot ao iniciar
-- INSERT IGNORE evita erro se os dados ja existirem
-- =================================================

INSERT IGNORE INTO produtos (id, nome, preco, estoque) VALUES (1, 'Baozi de Carne de Porco', 8.50, true);
INSERT IGNORE INTO produtos (id, nome, preco, estoque) VALUES (2, 'Baozi de Frango com Gengibre', 8.00, true);
INSERT IGNORE INTO produtos (id, nome, preco, estoque) VALUES (3, 'Baozi Doce de Feijao Vermelho', 7.50, false);

INSERT IGNORE INTO clientes (id, nome, cliente_desde) VALUES (1, 'Ana Lima', '2024-01-10');
INSERT IGNORE INTO clientes (id, nome, cliente_desde) VALUES (2, 'Carlos Souza', '2024-03-22');
INSERT IGNORE INTO clientes (id, nome, cliente_desde) VALUES (3, 'Maria Oliveira', '2025-06-01');

INSERT IGNORE INTO pedidos (id, cliente_id, produto_id, quantidade) VALUES (1, 1, 1, 3);
INSERT IGNORE INTO pedidos (id, cliente_id, produto_id, quantidade) VALUES (2, 2, 2, 5);
INSERT IGNORE INTO pedidos (id, cliente_id, produto_id, quantidade) VALUES (3, 3, 1, 2);
