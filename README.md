# 📚 Introdução a Testes Unitários em Java com JUnit e JaCoCo
Projeto desenvolvido pelo professor Lucas Goulart Silva, com foco na prática de testes unitários em Java, utilizando JUnit 5 e análise de cobertura com JaCoCo.

## 🎯 Objetivo
- aplicar testes com JUnit 5, cobrindo casos de sucesso e casos de erro.
- Validação de regras de negócio.
- Trabalhar com tratamento de exceções.
- Cobertura de testes utilizando JaCoCo.

## 🧩 Funcionalidades
### Calculadora de Média Simples
Responsável por calcular a média das notas de um aluno.
<br>

#### Regras:
- A classe contém um conjunto de notas.
- A média deve ser calculada somando todas as notas e dividindo pela quantidade de elementos.
- Caso nenhuma nota seja encontrada, ou caso alguma nota seja menor que 0 ou maior que 10, uma exceção deve ser lançada.

#### Testes implementados
- Cálculo correto da média
- Lançamento de exceção para lista vazia
- Lançamento de exceção para nota inválida

---

### Calculadora de Compra Simples
Responsável por calcular o valor total de uma compra com desconto.
<br>
**Regras:**
- A classe contém um conjunto de valores dos itens da compra.
- A classe pode conter um valor de desconto.
- O valor total deve ser calculado somando todos os preços e subtraindo o desconto, caso ele seja maior que 0.
- Caso nenhum valor seja encontrado, ou caso algum valor seja menor que 0, uma exceção deve ser lançada.
- Caso o valor do desconto seja menor que 0, uma exceção deve ser lançada.

#### Testes implementados
- Cálculo correto do valor total com desconto e sem desconto.
- Lançamento de exceção para lista vazia.
- Lançamento de exceção para preço inválido.
- Lançamento de exceção para desconto inválido.


