# Desafio Técnico: LinkedIn - Recomendação de Conexões (Grafo) 🕸️

## 📝 Contexto
Sugerir conexões ("Pessoas que você talvez conheça") baseia-se na premissa de triângulos abertos: Se A conhece B, e B conhece C, existe uma alta probabilidade de A querer conhecer C. Quanto mais conexões em comum (B1, B2, B3...), mais forte a recomendação.

## 🚀 Requisitos Funcionais
1.  **Dados de Entrada:** Uma tabela de `Users` e uma tabela de `Connections` (N:N).
2.  **Processamento Batch:**
    * Ler cada usuário do sistema.
    * Encontrar "Amigos de Amigos" (2º grau).
    * Excluir quem já é amigo (1º grau).
    * Contar conexões em comum.
3.  **Saída:** Salvar na tabela `Recommendations` (User, SuggestedUser, MutualCount).

## 🧠 Conceitos-Chave & Arquitetura
* **Graph Traversal (Travessia de Grafo):** Navegar de nó em nó.
* **Native Query Optimization:** Usar o banco de dados para fazer o "Join Pesado", em vez de trazer dados para o Java.
* **Batch ItemProcessor:** Onde a lógica de "filtro de já conectados" acontece.

## 🛠️ Tecnologias
* Java 17 / Spring Boot 3
* Spring Batch
* JDBC Template (Para performance pura)