-- =========================================================
-- SistemaSkill.sql
-- Modelagem do banco de dados para o Sistema de Skills
-- PostgreSQL
-- =========================================================

-- =========================================================
-- SEQUENCES
-- =========================================================

CREATE SEQUENCE seq_usuario
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

CREATE SEQUENCE seq_skill
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

CREATE SEQUENCE seq_usuario_skill
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

-- =========================================================
-- TABELA: usuario
-- Armazena os dados de login do usuário
-- =========================================================

CREATE TABLE usuario (
    id              BIGINT          NOT NULL DEFAULT nextval('seq_usuario'),
    login           VARCHAR(100)    NOT NULL,
    senha           VARCHAR(255)    NOT NULL, -- senha criptografada (BCrypt)
    data_cadastro   TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_usuario PRIMARY KEY (id),
    CONSTRAINT uq_usuario_login UNIQUE (login)
);

ALTER SEQUENCE seq_usuario OWNED BY usuario.id;

-- =========================================================
-- TABELA: skill
-- Catálogo de skills disponíveis no sistema
-- (é o que preenche a combo de seleção na tela Home)
-- =========================================================

CREATE TABLE skill (
    id              BIGINT          NOT NULL DEFAULT nextval('seq_skill'),
    nome            VARCHAR(100)    NOT NULL,
    descricao       VARCHAR(500),
    imagem_url      VARCHAR(500),

    CONSTRAINT pk_skill PRIMARY KEY (id),
    CONSTRAINT uq_skill_nome UNIQUE (nome)
);

ALTER SEQUENCE seq_skill OWNED BY skill.id;

-- =========================================================
-- TABELA: usuario_skill (associativa)
-- Relaciona um usuário a uma skill, com o level (versão)
-- =========================================================

CREATE TABLE usuario_skill (
    id              BIGINT          NOT NULL DEFAULT nextval('seq_usuario_skill'),
    usuario_id      BIGINT          NOT NULL,
    skill_id        BIGINT          NOT NULL,
    level           VARCHAR(50)     NOT NULL,
    data_associacao TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_usuario_skill PRIMARY KEY (id),
    CONSTRAINT fk_usuario_skill_usuario FOREIGN KEY (usuario_id)
        REFERENCES usuario (id) ON DELETE CASCADE,
    CONSTRAINT fk_usuario_skill_skill FOREIGN KEY (skill_id)
        REFERENCES skill (id) ON DELETE CASCADE,
    CONSTRAINT uq_usuario_skill_usuario_skill UNIQUE (usuario_id, skill_id)
);

ALTER SEQUENCE seq_usuario_skill OWNED BY usuario_skill.id;

-- =========================================================
-- ÍNDICES DE APOIO
-- =========================================================

CREATE INDEX idx_usuario_skill_usuario_id ON usuario_skill (usuario_id);
CREATE INDEX idx_usuario_skill_skill_id ON usuario_skill (skill_id);

-- =========================================================
-- DADOS DE EXEMPLO (opcional, útil para popular a combo
-- de skills e testar a interface sem depender de cadastro manual)
-- =========================================================

INSERT INTO skill (id, nome, descricao, imagem_url) VALUES
    (nextval('seq_skill'), 'Java', 'Linguagem de programação orientada a objetos', 'https://cdn.jsdelivr.net/gh/devicons/devicon/icons/java/java-original.svg'),
    (nextval('seq_skill'), 'React', 'Biblioteca JavaScript para construção de interfaces', 'https://cdn.jsdelivr.net/gh/devicons/devicon/icons/react/react-original.svg'),
    (nextval('seq_skill'), 'PostgreSQL', 'Sistema de gerenciamento de banco de dados relacional', 'https://cdn.jsdelivr.net/gh/devicons/devicon/icons/postgresql/postgresql-original.svg'),
    (nextval('seq_skill'), 'Spring Boot', 'Framework Java para criação de aplicações', 'https://cdn.jsdelivr.net/gh/devicons/devicon/icons/spring/spring-original.svg');
