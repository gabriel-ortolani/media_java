# 🎓 Sistema de Cadastro de Alunos em Java

## 📌 Descrição

Este projeto é um sistema simples de gerenciamento de alunos desenvolvido em Java.
O programa roda no terminal e permite cadastrar alunos, adicionar notas, calcular a média e verificar a situação acadêmica de cada aluno.

---

## ⚙️ Funcionalidades

O sistema possui um menu interativo com as seguintes opções:

### 1. Cadastrar aluno

* Cadastro com:

  * Nome
  * Matrícula
* O aluno é cadastrado inicialmente com média 0

---

### 2. Adicionar notas

* O usuário informa a matrícula do aluno
* Define a quantidade de notas
* Insere as notas uma por uma
* O sistema calcula automaticamente a média

---

### 3. Listar alunos

* Exibe todos os alunos cadastrados:

  * Nome
  * Matrícula
  * Média

---

### 4. Ver situação do aluno

* O usuário informa a matrícula
* O sistema mostra:

  * Média do aluno
  * Situação acadêmica:

    * ✅ Aprovado (média ≥ 7)
    * ⚠️ Recuperação (média ≥ 5 e < 7)
    * ❌ Reprovado (média < 5)

---

## 🧠 Regras do sistema

* A média é calculada automaticamente com base nas notas inseridas
* A busca de alunos é feita pela matrícula
* O sistema valida se o aluno existe antes de atualizar os dados

---

## 🛠️ Tecnologias utilizadas

* Java
* Scanner (entrada de dados)
* ArrayList (armazenamento dos alunos)

---

## 📚 Estrutura do projeto

### Classe `aluno`

Representa um aluno com:

* `nome`
* `matricula`
* `media`

---

### Classe `App`

Responsável por:

* Menu interativo
* Controle das funcionalidades
* Manipulação da lista de alunos

---

## ▶️ Como executar

1. Compile o programa:

```bash
javac App.java
```

2. Execute:

```bash
java App
```

---

## 💡 Lógica utilizada

* Uso de `ArrayList` para armazenar alunos
* Estrutura de repetição (`do-while`) para manter o menu ativo
* Laços `for` para busca e cálculo de média
* Condicionais (`if/else`) para determinar a situação do aluno

---


## 👨‍💻 Autor

Projeto desenvolvido para prática de lógica de programação e Java.
