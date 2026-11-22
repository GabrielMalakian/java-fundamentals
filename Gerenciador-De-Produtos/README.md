# Gerenciador de Produtos

Projeto desenvolvido em Java com o objetivo de praticar os fundamentos da programação orientada a objetos e a manipulação de arrays.

## Sobre o projeto

O Gerenciador de Produtos é uma aplicação executada pelo terminal que permite cadastrar três produtos, armazenando seus nomes e preços, e exibir as informações cadastradas.

O projeto faz parte do repositório [java-fundamentals](https://github.com/GabrielMalakian/java-fundamentals), criado para reunir exercícios práticos durante meu aprendizado de Java.

## Funcionalidades

- Cadastro de três produtos pelo terminal.
- Armazenamento dos produtos em um array.
- Validação de preços, impedindo a atribuição de valores menores ou iguais a zero.
- Exibição dos dados dos produtos cadastrados.
- Contagem da quantidade de produtos cadastrados.

## Tecnologias e conceitos

- Java
- Programação Orientada a Objetos (POO)
- Classes e objetos
- Encapsulamento
- Construtores
- Getters e Setters
- Arrays
- Estruturas de repetição (`for` e `for-each`)
- Entrada de dados com `Scanner`
- Formatação de números com `Locale` e `printf`

## Estrutura do projeto

```text
Gerenciador-De-Produtos/
├── .gitignore
├── README.md
└── src/
    ├── Main.java
    └── Product.java
```

## Como executar

**1. Clone o repositório:**

```bash
git clone https://github.com/GabrielMalakian/java-fundamentals.git
```

**2. Entre na pasta do projeto:**

```bash
cd java-fundamentals/Gerenciador-De-Produtos
```

**3. Compile os arquivos Java:**

```bash
javac -d bin src/*.java
```

**4. Execute a aplicação:**

```bash
java -cp bin Main
```

## Objetivo de aprendizagem

Este exercício foi desenvolvido para consolidar os fundamentos de Java, especialmente a criação de classes, encapsulamento, manipulação de arrays e estruturas de repetição.

---

Desenvolvido como parte da minha jornada de aprendizado em Java Back-end.