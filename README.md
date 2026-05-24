# RPG Java

Projeto de RPG em Java com sistema de combate, cenários e testes unitários.

## Visão geral

Este projeto implementa um pequeno jogo de RPG em Java com classes de personagem, inimigos, efeitos e combate. Ele também inclui testes unitários usando JUnit 5 para garantir a qualidade do código.

## Estrutura do projeto

- `pom.xml` - Configuração do Maven
- `src/main/java` - Código-fonte do jogo
  - `im` - Classes de interface e lógica do jogo (Cenarios, Combate, Main, Rpg)
  - `models` - Modelos de domínio (Heroi, Inimigo, Personagem)
  - `efects` - Lógica de efeitos especiais
- `src/test/java` - Testes unitários com JUnit 5

## Como executar

### Pré-requisitos

- Java 21
- Maven

### Compilar e rodar

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="im.Main"
```

> Se o plugin `exec-maven-plugin` não estiver configurado, execute o `Main` diretamente a partir da sua IDE.

## Executar testes

```bash
mvn test
```

## Boas práticas

- Código organizado em pacotes coesos
- Cobertura básica via testes unitários
- `.gitignore` preparado para evitar arquivos gerados

## Nome do projeto

`RPG Java`

## Sugestões de evolução

- adicionar persistência de estado
- implementar mais habilidades e classes
- inserir histórico e narrativas dinâmicas
- criar interface gráfica ou versão web
