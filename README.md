# Airbnb Clone API 🏡

API REST construída em Spring Boot que simula um sistema de reserva de casas, similar ao Airbnb. Este projeto inclui autenticação de usuários (inquilino e proprietário), gerenciamento de casas e criação de reservas com validação de disponibilidade.

## 🚀 Tecnologias Utilizadas

* **Java 21 + Spring Boot 3**: Framework robusto para desenvolvimento de aplicações Java.
* **Spring Security + JWT**: Segurança da API com autenticação baseada em JSON Web Tokens.
* **Spring Data JPA + PostgreSQL**: Persistência de dados com um banco de dados relacional.
* **ModelMapper**: Ferramenta para mapeamento de objetos DTOs para entidades e vice-versa.
* **Docker & Docker Compose**: Gerenciamento e orquestração de containers para ambiente de desenvolvimento.
* **Testes de Integração com RestAssured**: Validação das funcionalidades da API.

## ⚙️ Funcionalidades

* Registro e autenticação de usuários (`TENANT` e `LANDLORD`).
* CRUD (Create, Read, Update, Delete) de casas.
* Criação de reservas (com validação de conflito de datas para garantir a disponibilidade).
* Listagem de reservas associadas ao usuário logado.

## 📦 Como Rodar o Projeto

Já possue alguns testes de integreção em *RestAssured* se só usar para testes, se não:

Siga os passos abaixo para colocar a API em funcionamento em seu ambiente.


### Clonar o Repositório

Primeiro, clone o repositório para sua máquina local e navegue até o diretório do projeto:

```bash
git clone [https://github.com/Fabricio976/dsc-project-airbnb.git](https://github.com/Fabricio976/dsc-project-airbnb.git)
cd airbnb
```
### Rodar com Docker Compose

O projeto já inclui `Dockerfile` e `docker-compose.yml`

```bash
docker-compose up --build
```
### Exemplos de endpoints

- Registro de usuário: `POST /auth/register/`
- Login: `POST /auth/login`
- Criar casa: `POST /house`
- Criar reserva: `POST /booking`


