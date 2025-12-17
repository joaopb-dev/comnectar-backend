CREATE TABLE pessoa (
    --id_hash CHAR(32) PRIMARY KEY,
    id_hash VARCHAR(32) PRIMARY KEY,

    -- Discriminador de herança (PF / PJ)
    tipo_pessoa VARCHAR(2) NOT NULL,

    nome VARCHAR(100) NOT NULL,

    -- CPF da PF ou CPF do representante da PJ
    --cpf CHAR(11) NOT NULL,
    cpf VARCHAR(11) NOT NULL,

    --estado CHAR(2) NOT NULL,
    estado VARCHAR(2) NOT NULL,
    municipio VARCHAR(50) NOT NULL,
    endereco VARCHAR(200) NOT NULL,

    email VARCHAR(50),
    whatsapp VARCHAR(20),
    website VARCHAR(50),

    -- Campos exclusivos de PJ (podem ser NULL)
    --cnpj CHAR(14) UNIQUE,
    cnpj VARCHAR(14) UNIQUE,
    nome_fantasia VARCHAR(255),

    -- Garantias mínimas de integridade
    CONSTRAINT chk_tipo_pessoa
        CHECK (tipo_pessoa IN ('PF', 'PJ'))
);
