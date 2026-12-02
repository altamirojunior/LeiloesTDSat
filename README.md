# LeiloesTDSat

## Sobre o projeto

Sistema desktop para uma casa de leilões, que informatiza o controle dos produtos leiloados. Com ele é possível cadastrar produtos (nome e valor) e acompanhar a listagem dos itens com o seu status, como "A Venda" ou "Vendido".

O projeto faz parte da UC11 – Gerenciar a configuração e versionamento de software, do curso Técnico em Desenvolvimento de Sistemas (Senac EAD), e é versionado com Git e GitHub.

## Tecnologias utilizadas

- Java (Swing, interfaces feitas no NetBeans)
- MySQL (banco de dados `uc11`, tabela `produtos`)
- JDBC com o MySQL Connector/J
- Git e GitHub (versionamento)

## Como executar

1. Execute no MySQL o script `banco/uc11.sql`: ele cria o banco `uc11` e a tabela `produtos` com alguns itens.
2. Se o seu MySQL tiver senha, copie o arquivo `db.properties.exemplo` com o nome `db.properties` e preencha o usuário e a senha. Esse arquivo fica fora do Git. Sem ele, o sistema conecta como `root` sem senha.
3. Abra o projeto no NetBeans e execute: a tela principal é a de cadastro (`cadastroVIEW`).
