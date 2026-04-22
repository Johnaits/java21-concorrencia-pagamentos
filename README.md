# Motor de Validação de Pagamentos em Lote (Java 21) 🚀

Este projeto é uma prova de conceito (PoC) arquitetural focada em processamento de alta concorrência e modelagem de domínio rica, utilizando as features mais modernas do **Java 21**.

## 🎯 O Desafio
O objetivo era construir um mini-gateway capaz de processar um lote de 5.000 pagamentos simultâneos no menor tempo possível, aplicando regras de negócio específicas para diferentes métodos de pagamento (Pix, Cartão de Crédito e Boleto), sem comprometer a integridade dos dados e sem esgotar os recursos do sistema operacional.

## 🏗️ Decisões Arquiteturais

* **Domain-Driven Design (DDD) Nativo:** * Utilização de **Records** para modelar *Value Objects* imutáveis (`Pagamento`, `Pix`, etc.), garantindo *Fail-Fast* com validações no construtor compacto.
    * Uso de **Sealed Interfaces** (`MetodoPagamento`, `ResultadoPagamento`) para criar fronteiras de domínio estritamente fechadas, impedindo a criação de estados inválidos na aplicação.
* **Pattern Matching (Switch Expressions):**
    * Eliminação de cadeias complexas de `if/else` e coerções de tipo (`instanceof`). O fluxo de processamento utiliza o *Switch* moderno para desestruturar objetos e aplicar regras de negócio de forma exaustiva e segura.
* **Alta Concorrência com Virtual Threads (Project Loom):**
    * Substituição do pool tradicional de *Platform Threads* (que causam gargalos de I/O e alto consumo de RAM) por `Executors.newVirtualThreadPerTaskExecutor()`. Isso permitiu o processamento de milhares de tarefas bloqueantes quase instantaneamente.
* **Thread-Safety sem Gargalos:**
    * Resolução de *Race Conditions* (Condição de Corrida) na totalização dos valores processados utilizando `AtomicReference<BigDecimal>`. A estratégia substitui bloqueios pesados (`synchronized`) por operações de Compare-And-Swap (CAS) direto em nível de hardware.

## 🛠️ Tecnologias Utilizadas
* Java 21 (Eclipse Temurin)
* Concorrência: Virtual Threads & `java.util.concurrent.atomic`

---
*Desenvolvido como estudo de caso para arquitetura backend moderna.*