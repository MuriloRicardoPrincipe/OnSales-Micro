CREATE TABLE produto (
    id BINARY(16) NOT NULL,
    nome VARCHAR(255) NOT NULL,
    descricao VARCHAR(255) NOT NULL,
    preco DECIMAL(15,2) NOT NULL,
    ativo BOOLEAN DEFAULT TRUE,
    criacao DATETIME NOT NULL,
    atualizado DATETIME NOT NULL,
    PRIMARY KEY (id)
);