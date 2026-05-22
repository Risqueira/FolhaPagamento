# Folha de Pagamento - Android Studio

## Descrição

Aplicativo Android desenvolvido em Java no Android Studio para realizar o cálculo de folha de pagamento de funcionários.

O sistema permite inserir os dados do funcionário, calcular descontos de INSS e IR, verificar direito ao salário-família e exibir o salário líquido final.

---

# Funcionalidades

## Entrada de Dados

O aplicativo possui os seguintes campos:

* Nome do Funcionário
* Salário Bruto
* Número de Filhos
* Seleção de Sexo:

  * Masculino
  * Feminino

---

# Cálculos Realizados

## Desconto do INSS

| Faixa Salarial              | Desconto |
| --------------------------- | -------- |
| Até R$ 1.212,00             | 7,5%     |
| R$ 1.212,01 até R$ 2.427,35 | 9%       |
| R$ 2.427,36 até R$ 3.641,03 | 12%      |
| R$ 3.641,04 até R$ 7.087,22 | 14%      |

---

## Desconto do IR

| Faixa Salarial              | Desconto |
| --------------------------- | -------- |
| Até R$ 1.903,98             | Isento   |
| R$ 1.903,99 até R$ 2.826,65 | 7,5%     |
| R$ 2.826,66 até R$ 3.751,05 | 15%      |
| R$ 3.751,06 até R$ 4.664,68 | 22,5%    |

---

## Salário Família

Funcionários com salário bruto de até R$ 1.212,00 recebem:

* R$ 56,47 por filho

---

# Fórmula Utilizada

Salário Líquido:

```java
SalarioLiquido = SalarioBruto - (INSS + IR) + SalarioFamilia;
```

---

# Funcionalidades Extras

## Validações

O sistema realiza validações para:

* Campos vazios
* Salário negativo
* Número de filhos negativo

Caso haja erro, o aplicativo exibe mensagens utilizando Toast.

---

## Tratamento de Exceções

Foi utilizado:

```java
try {
   // cálculos
} catch (Exception e) {
   // mensagens de erro
}
```

para evitar falhas na aplicação.

---

# Interface do Usuário

O aplicativo possui:

* Botão Calcular
* Botão Limpar
* Exibição dos resultados:

  * INSS
  * IR
  * Salário Líquido

Também utiliza:

* RadioButtons
* EditTexts
* TextView
* Toasts

---

# Tecnologias Utilizadas

* Java
* Android Studio
* XML
* Android SDK

---

# Estrutura do Projeto

```plaintext
app/
 ├── java/
 │    └── br.ulbra.folhapagamento/
 │           └── MainActivity.java
 │
 └── res/
      ├── layout/
      │      └── activity_main.xml
      │
      └── values/
             └── strings.xml
```

---

# Melhorias Futuras

* Melhorar o layout visual
* Adicionar ícones
* Utilizar ConstraintLayout
* Implementar histórico de cálculos
* Exportar folha de pagamento em PDF

---

# Autor

Projeto desenvolvido para estudo de desenvolvimento Android utilizando Java e Android Studio.
