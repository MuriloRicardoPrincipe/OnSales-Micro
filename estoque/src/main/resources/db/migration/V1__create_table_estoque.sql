CREATE TABLE estoque (
    id BINARY(16) NOT NULL,
    produto_id BINARY(16) NOT NULL,
    quantidade INT NOT NULL DEFAULT 0,
    quantidade_minima INT NOT NULL DEFAULT 0,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    criacao DATETIME NOT NULL,
    atualizado DATETIME NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_estoque_produto (produto_id)
);
