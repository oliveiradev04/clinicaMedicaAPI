# 🏥 Clínica Médica API

API REST desenvolvida com Java, Spring Boot e PostgreSQL para gerenciamento de uma clínica médica.

O sistema permite o cadastro e gerenciamento de médicos, pacientes, especialidades e consultas, utilizando boas práticas de desenvolvimento backend com arquitetura em camadas.

---

## 🚀 Tecnologias Utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Flyway
- Maven

---

## 📋 Funcionalidades

### Médicos

- Cadastrar médico
- Listar médicos
- Buscar médico por ID
- Atualizar médico
- Remover médico

### Pacientes

- Cadastrar paciente
- Listar pacientes
- Buscar paciente por ID
- Atualizar paciente
- Remover paciente

### Especialidades

- Cadastrar especialidade
- Listar especialidades
- Buscar especialidade por ID
- Atualizar especialidade
- Remover especialidade

### Consultas

- Agendar consulta
- Listar consultas
- Buscar consulta por ID
- Atualizar consulta
- Cancelar/remover consulta

---

## 🔗 Relacionamentos

- Uma especialidade pode possuir vários médicos.
- Um médico pertence a uma especialidade.
- Um paciente pode possuir várias consultas.
- Um médico pode realizar várias consultas.
- Cada consulta pertence a um médico e a um paciente.

---

## 📌 Endpoints

### Médicos

| Método | Endpoint |
| ------ | -------- |
| GET | /v1/medico |
| GET | /v1/medico/{id} |
| POST | /v1/medico |
| PUT | /v1/medico/{id} |
| DELETE | /v1/medico/{id} |

### Pacientes

| Método | Endpoint |
| ------ | -------- |
| GET | /v1/paciente |
| GET | /v1/paciente/{id} |
| POST | /v1/paciente |
| PUT | /v1/paciente/{id} |
| DELETE | /v1/paciente/{id} |

### Especialidades

| Método | Endpoint |
| ------ | -------- |
| GET | /v1/especialidade |
| GET | /v1/especialidade/{id} |
| POST | /v1/especialidade |
| PUT | /v1/especialidade/{id} |
| DELETE | /v1/especialidade/{id} |

### Consultas

| Método | Endpoint |
| ------ | -------- |
| GET | /v1/consulta |
| GET | /v1/consulta/{id} |
| POST | /v1/consulta |
| PUT | /v1/consulta/{id} |
| DELETE | /v1/consulta/{id} |

---

## ⚙️ Configuração

1. Clone o repositório

```bash
git clone https://github.com/seu-usuario/clinica-medica-api.git
```

2. Configure o PostgreSQL

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/clinica-medica
spring.datasource.username=postgres
spring.datasource.password=sua_senha
```

3. Execute o projeto

```bash
./mvnw spring-boot:run
```

---

## 🎯 Objetivo do Projeto

Este projeto foi desenvolvido com foco em estudos de:

- API REST
- Spring Boot
- Spring Data JPA
- Relacionamentos entre entidades
- PostgreSQL
- Migrações com Flyway
- Arquitetura em camadas

---

## 👨‍💻 Autor

**Demétrius Oliveira**

Estudante de Análise e Desenvolvimento de Sistemas e desenvolvedor Backend em formação.

GitHub: https://github.com/oliveiradev04
