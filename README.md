# OnSales

Sistema de vendas desenvolvido para estudo e prática de arquitetura moderna com foco em eventos, mensageria e boas práticas de backend.

## 🚀 Visão Geral

O **OnSales** é um projeto criado para simular um sistema de vendas real, inicialmente em formato monolítico, com evolução planejada para microserviços orientados a eventos utilizando **Kafka** e **RabbitMQ**.

O objetivo principal é aprofundar conceitos como:
- Comunicação assíncrona
- Processamento de eventos
- Idempotência
- Retry e Dead Letter Topic (DLT)
- Observabilidade

---

## 🧱 Arquitetura

- Microserviços https://github.com/MuriloRicardoPrincipe/OnSales-Micro
- Arquitetura orientada a eventos (Event-Driven Architecture)

Serviços planejados:
- Venda em desenvolvimento
- Marketing em desenvolvimento
- Estoque
- Produto

---

## 🛠️ Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Kafka
- Spring Retry
- Spring Security em desenvolvimento
- Java jwt em desenvolvimento
- Springdoc
- Docker / Docker Compose
- Kafka
- JUnit 5 e Mockito
- Spring Boot DevTools
- Spring Web
- Spring Data JPA
- Lombok
- Validation
- MySQL Driver
- Flyway Migration
- spring batch

---

## 📦 Estrutura do Projeto

```text
onsales/
├── venda-service
├── estoque-service
├── produto-service
├── docker/
│   └── docker-compose.yml
└── README.md
