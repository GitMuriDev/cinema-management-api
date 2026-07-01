<div align="center">

# 🎬 Cinema Manager API — Sistema de Gestão de Filmes e Reservas

Uma API REST completa e robusta para gerenciamento de cinemas, venda de ingressos, controle de sessões e assentos.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?style=for-the-badge&logo=spring-security&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-00000F?style=for-the-badge&logo=mysql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)

</div>

---

## 📋 Sobre o Projeto

O **Cinema Manager** é o backend completo de um sistema de venda de ingressos de cinema. O projeto foi construído do zero para treinar, na prática, os pilares de uma aplicação corporativa em Java, priorizando desacoplamento, segurança e facilidade de deploy local.

### 🚀 Destaques Técnicos

* **Arquitetura em Camadas:** Divisão clara de responsabilidades seguindo o padrão (`Controller` ➔ `Service` ➔ `Repository` ➔ `Model`).
* **Padrão DTO:** Uso do recurso `record` do Java para tráfego seguro de dados entre as camadas de Request e Response, separando a complexidade do banco da regra de negócio.
* **Autenticação Stateless:** Segurança baseada em JWT (JSON Web Tokens) com controle e autorização de acesso baseados em papéis (`ADMIN` e `USUARIO`).
* **Prevenção de Overbooking:** Antes de criar uma reserva, o sistema confere se *todos* os assentos pedidos estão livres — se um já estiver ocupado, nada é gravado. A operação inteira roda dentro de uma transação (`@Transactional`), garantindo o princípio de "tudo ou nada".
* **Detecção de Conflito de Horário:** Ao criar uma sessão, uma query JPQL verifica se já existe outra sessão na mesma sala com sobreposição de horário, usando o teste clássico de intervalos.
* **Disponibilidade Calculada, Não Armazenada:** O campo `disponivel` de um assento não existe como coluna no banco — ele é calculado na hora, cruzando os assentos da sala com as reservas ativas daquela sessão.
* **Geração Procedural de Assentos:** Ao criar uma sala (ex.: 4 fileiras × 8 assentos), o sistema gera automaticamente os assentos de A1–A8, B1–B8, C1–C8, D1–D8 no banco de dados.
* **Gestão de Imagens Local:** Upload e persistência das referências textuais e caminhos dos pôsteres de filmes diretamente vinculados à tabela no banco de dados MySQL local.
* **Segurança de Propriedade do Dado:** Um usuário só pode cancelar a *própria* reserva — a verificação compara o e-mail do token com o dono da reserva, não apenas se o usuário está logado.
* **Tratamento de Erro Padronizado:** `@RestControllerAdvice` converte exceções de negócio em respostas JSON consistentes (`status`, `erro`, `mensagem`, `timestamp`), e o próprio filtro JWT devolve 401 com corpo JSON em vez de uma página de erro genérica.

---

## 🛠️ Stack Técnica

| Camada | Tecnologia |
| :--- | :--- |
| **Linguagem** | Java 21 |
| **Framework** | Spring Boot 4.0.6 (Web MVC, Data JPA, Security, Validation) |
| **Banco de dados** | MySQL (Persistência Local Relacional) |
| **Autenticação** | JWT — JJWT 0.12.5 (api/impl/jackson) + BCrypt |
| **Documentação** | Swagger / OpenAPI — springdoc-openapi 3.0.2 |
| **Build** | Maven (com Maven Wrapper) |
| **Boilerplate** | Lombok (`@Getter`, `@Setter`, `@EqualsAndHashCode`) |
| **Validação** | Jakarta Bean Validation (`@NotBlank`, `@NotNull`, `@Email`, `@Min`) |
| **Containerização** | Docker (build multi-stage) + Docker Compose |

---

## 🐳 Como Rodar o Projeto com Docker

Certifique-se de ter o **Docker** e o **Docker Compose** instalados na sua máquina.

1. Clone o repositório para o seu ambiente local.
2. Na raiz do projeto (onde se encontra o arquivo `docker-compose.yml`), execute o comando abaixo no terminal:

```bash
docker-compose up -d