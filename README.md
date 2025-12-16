# Padrão Interpreter - Cálculo de Salário Líquido

Este projeto demonstra a aplicação do padrão de projeto comportamental **Interpreter** (Interpretador) em Java. O objetivo é interpretar e avaliar expressões aritméticas definidas dinamicamente por uma regra de negócio ("Fórmula da Empresa") para calcular o salário líquido de funcionários.

## Sobre o Projeto

O sistema permite que uma empresa defina uma fórmula textual para o cálculo de salários e que essa fórmula seja interpretada em tempo de execução utilizando os dados de cada funcionário.

A lógica de interpretação matemática foi reutilizada de um interpretador aritmético genérico, demonstrando a flexibilidade do padrão ao desacoplar a gramática (operações matemáticas) do contexto de uso (Escola vs Empresa).

### Fórmula Utilizada
A regra de negócio atual definida pela classe `Empresa` é:

```text
salarioBase + bonus - imposto
```

## Estrutura do Projeto

### Núcleo do Interpretador (Genérico)
Classes responsáveis por interpretar a string e realizar as operações matemáticas. Elas não conhecem a regra de negócio de "Salário".

- **InterpretadorExpressao:** Interface comum para todas as expressões.

- **InterpretadorExpressoesAritmeticas:** Classe principal que realiza o parse da string, identifica os tokens (números e operadores) e constrói a pilha de execução.

- **Operações:** Adicao, Subtracao, Multiplicacao, Divisao.

- **Numero:** Expressão terminal que representa os valores numéricos.

### Contexto de Negócio (Específico)
Classes que adaptam o interpretador para o cenário de Recursos Humanos.

- **Empresa:** Define a fórmula do cálculo ("salarioBase + bonus - imposto") e atua como o Client que configura o interpretador, substituindo as variáveis da fórmula pelos valores reais.

- **Funcionario:** Objeto de domínio que contém os dados (salarioBase, bonus, imposto) e solicita o cálculo à Empresa.

## Diagrama de Classes
![Diagrama de Classes](PadraoInterpreter.png)
