CREATE TABLE alunos
(
    id              BIGSERIAL PRIMARY KEY,
    nome            VARCHAR(100)                       NOT NULL,
    email           VARCHAR(100) UNIQUE                NOT NULL,
    data_nascimento DATE                               NOT NULL,
    sexo            CHAR(1)                            NOT NULL,
    telefone        VARCHAR(15),
    observacoes     TEXT,
    endereco        VARCHAR(150),
    numero_endereco VARCHAR(20),
    complemento     VARCHAR(100),
    bairro          VARCHAR(50),
    cidade          VARCHAR(50),
    estado          VARCHAR(2),
    cep             VARCHAR(8),
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_alunos_sexo
        CHECK (sexo IN ('M', 'F'))
);

CREATE TABLE modalidades
(
    id    BIGSERIAL PRIMARY KEY,
    nome  VARCHAR(100) NOT NULL,
    ativo BOOLEAN      NOT NULL DEFAULT TRUE
);

CREATE TABLE graduacoes
(
    id            BIGSERIAL PRIMARY KEY,
    nome          VARCHAR(100) NOT NULL,
    modalidade_id BIGINT       NOT NULL,

    CONSTRAINT fk_graduacoes_modalidades
        FOREIGN KEY (modalidade_id)
            REFERENCES modalidades (id),

    CONSTRAINT uk_graduacoes_modalidade_nome
        UNIQUE (modalidade_id, nome)
);

CREATE TABLE planos
(
    id            BIGSERIAL PRIMARY KEY,
    nome          VARCHAR(100)   NOT NULL,
    modalidade_id BIGINT         NOT NULL,
    valor         DECIMAL(10, 2) NOT NULL,
    ativo         BOOLEAN        NOT NULL DEFAULT TRUE,

    CONSTRAINT fk_planos_modalidades
        FOREIGN KEY (modalidade_id)
            REFERENCES modalidades (id),

    CONSTRAINT chk_planos_valor
        CHECK (valor >= 0),

    CONSTRAINT uk_planos_modalidade_nome
        UNIQUE (modalidade_id, nome)
);

CREATE TABLE matriculas
(
    id                BIGSERIAL PRIMARY KEY,
    aluno_id          BIGINT      NOT NULL,
    data_matricula    DATE        NOT NULL DEFAULT CURRENT_DATE,
    dia_vencimento    INTEGER     NOT NULL,
    data_encerramento DATE,
    status            VARCHAR(20) NOT NULL DEFAULT 'ATIVA',

    CONSTRAINT fk_matriculas_alunos
        FOREIGN KEY (aluno_id)
            REFERENCES alunos (id),

    CONSTRAINT chk_matriculas_dia_vencimento
        CHECK (dia_vencimento BETWEEN 1 AND 31),

    CONSTRAINT chk_matriculas_status
        CHECK (status IN ('ATIVA', 'CANCELADA', 'SUSPENSA'))
);

CREATE TABLE matriculas_modalidades
(
    id            BIGSERIAL PRIMARY KEY,
    matricula_id  BIGINT NOT NULL,
    modalidade_id BIGINT NOT NULL,
    graduacao_id  BIGINT,
    plano_id      BIGINT NOT NULL,
    data_inicio   DATE   NOT NULL DEFAULT CURRENT_DATE,
    data_fim      DATE,

    CONSTRAINT fk_matriculas_modalidades_matriculas
        FOREIGN KEY (matricula_id)
            REFERENCES matriculas (id),

    CONSTRAINT fk_matriculas_modalidades_modalidades
        FOREIGN KEY (modalidade_id)
            REFERENCES modalidades (id),

    CONSTRAINT fk_matriculas_modalidades_graduacoes
        FOREIGN KEY (graduacao_id)
            REFERENCES graduacoes (id),

    CONSTRAINT fk_matriculas_modalidades_planos
        FOREIGN KEY (plano_id)
            REFERENCES planos (id),

    CONSTRAINT uk_matriculas_modalidades
        UNIQUE (matricula_id, modalidade_id),

    CONSTRAINT chk_matriculas_modalidades_datas
        CHECK (data_fim IS NULL OR data_fim >= data_inicio)
);

CREATE TABLE faturas
(
    id                BIGSERIAL PRIMARY KEY,
    matricula_id      BIGINT         NOT NULL,
    data_vencimento   DATE           NOT NULL,
    valor             NUMERIC(10, 2) NOT NULL,
    data_pagamento    TIMESTAMP,
    data_cancelamento DATE,
    status            VARCHAR(20)    NOT NULL DEFAULT 'ABERTA',

    CONSTRAINT fk_faturas_matriculas
        FOREIGN KEY (matricula_id)
            REFERENCES matriculas (id),

    CONSTRAINT chk_faturas_valor
        CHECK (valor >= 0),

    CONSTRAINT chk_faturas_status
        CHECK (status IN ('ABERTA', 'PAGA', 'CANCELADA', 'VENCIDA')),

    CONSTRAINT uk_faturas_matricula_vencimento
        UNIQUE (matricula_id, data_vencimento)
);

CREATE TABLE assiduidade
(
    id           BIGSERIAL PRIMARY KEY,
    matricula_id BIGINT    NOT NULL,
    data_entrada TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    data_saida   TIMESTAMP,

    CONSTRAINT fk_assiduidade_matriculas
        FOREIGN KEY (matricula_id)
            REFERENCES matriculas (id),

    CONSTRAINT chk_assiduidade_horarios
        CHECK (data_saida IS NULL OR data_saida >= data_entrada)
);