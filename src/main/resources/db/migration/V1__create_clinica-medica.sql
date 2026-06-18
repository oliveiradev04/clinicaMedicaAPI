CREATE TABLE especialidades(
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL
);

CREATE TABLE medicos(
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    crm VARCHAR(20) UNIQUE,
    telefone VARCHAR(20),
    email VARCHAR(150) UNIQUE,
    especialidade_id BIGINT NOT NULL,

    FOREIGN KEY (especialidade_id) REFERENCES especialidades(id)
);

CREATE TABLE pacientes(
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    cpf VARCHAR(11) UNIQUE,
    telefone VARCHAR(20),
    email VARCHAR(150),
    data_nascimento DATE
);

CREATE TABLE consultas(
    id BIGSERIAL PRIMARY KEY,
    data_hora TIMESTAMP NOT NULL,
    observacao VARCHAR(500),
    status VARCHAR(30) NOT NULL,
    medico_id BIGINT NOT NULL,
    paciente_id BIGINT NOT NULL,

    FOREIGN KEY (medico_id) REFERENCES medicos(id),
    FOREIGN KEY (paciente_id) REFERENCES pacientes(id)
);