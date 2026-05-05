> 🔁 Este projeto faz parte de uma série de evolução. Acompanhe a progressão: [sistema-padaria](https://github.com/Delattrin/sistema-padaria) → **sistema-padaria-oop** → [sistema-notificacoes-padaria](https://github.com/Delattrin/sistema-notificacoes-padaria) → [Padaria-stock](https://github.com/Delattrin/Padaria-stock)
# 🥖 Sistema Padaria — Versão OOP

Evolução do sistema de caixa para padaria, reescrito aplicando os princípios de **Orientação a Objetos** em Java. Este projeto é uma refatoração do [sistema-padaria](https://github.com/Delattrin/sistema-padaria), com foco em organização, encapsulamento e boas práticas.

## 📸 Preview

![Sistema rodando no terminal](screenshot-oop.png)

## 🚀 O que mudou em relação à versão anterior?

| Versão anterior | Versão OOP |
|----------------|------------|
| Código todo na `main` | Lógica separada em classes |
| Variáveis soltas | Atributos encapsulados com `private` |
| Acesso direto às variáveis | Acesso controlado via getters e setters |

## 🏗️ Estrutura do projeto

**Classe `Produto`**
- Representa um produto da padaria
- Atributos: `nome`, `preco`, `quantidade`
- Métodos: getters e setters para cada atributo

**Classe `Caixa`**
- Gerencia o total da venda
- Atributos: `totalvenda`
- Métodos: getter e setter para o total

**Classe `Main`**
- Cria os objetos e executa o fluxo do sistema

## 🧰 Tecnologias utilizadas

- Java
- IntelliJ IDEA

## ▶️ Como executar

1. Clone o repositório
```bash
git clone https://github.com/Delattrin/sistema-padaria-oop.git
```

2. Abra o projeto no IntelliJ IDEA

3. Execute o arquivo `Main.java`

## 📚 Conceitos aplicados

- Classes e objetos
- Atributos `private` (encapsulamento)
- Getters e setters
- Separação de responsabilidades entre classes

## 👤 Autor

**Kauã Delattre**  
[LinkedIn](https://linkedin.com/in/kaua-delattre-2a8646354/) • [GitHub](https://github.com/Delattrin)
