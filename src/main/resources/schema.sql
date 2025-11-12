CREATE TABLE prompt (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    modelo VARCHAR(100) NOT NULL,
    versao INT NOT NULL,
    conteudo VARCHAR(4000) NOT NULL,
    criado_em TIMESTAMP NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT uk_prompt_modelo_versao UNIQUE (modelo, versao)
);
