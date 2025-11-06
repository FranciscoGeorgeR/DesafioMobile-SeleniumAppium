# Projeto de Testes Automatizados (Java + Cucumber + Appium)

### Resumo
------
Este repositório contém um projeto Java de testes automatizados com Cucumber (BDD) e Appium para teste mobile. O build é gerenciado pelo Maven e os relatórios de execução ficam em `target/`.

### Estrutura principal
-------------------
- [pom.xml](pom.xml) — configuração do Maven.
- [src/main/java](src/main/java) — código-fonte da aplicação (se houver).
- [src/main/resources](src/main/resources) — recursos da aplicação.
- [src/test/java](src/test/java) — testes Java (page objects, runners, steps, etc.).
  - [src/test/java/pageObjects](src/test/java/pageObjects)
- [src/test/resources](src/test/resources) — features e recursos dos testes.
- [target](target) — saída do build e resultados dos testes.
  - [target/cucumber-reports/index.html](target/cucumber-reports/index.html) — relatório Cucumber gerado.
  - [target/cucucmber-reports/index.html](target/cucucmber-reports/index.html) — outro relatório (preserva nome gerado).
  - [target/screenshots](target/screenshots) — capturas de tela das execuções.
  - [target/test-classes/features](target/test-classes/features)
  - [target/test-classes/pageObjects](target/test-classes/pageObjects)
  - [target/test-classes/runners](target/test-classes/runners)
  - [target/test-classes/steps](target/test-classes/steps)
  - [target/test-classes/utils](target/test-classes/utils)

### Como executar
-------------
#### 1. Instalar dependências e rodar os testes:
```sh
mvn clean test
```

#### 2. Gerar apenas o build:
```sh
mvn clean package
```
### Relatórios e artefatos
Após execução, abra o relatório em: target/cucumber-reports/index.html ou target/cucucmber-reports/index.html.
Capturas de tela ficam em: target/screenshots.

### Dicas rápidas
Os Page Objects estão em src/test/java/pageObjects.
Features (cenários) geralmente ficam em src/test/resources ou em target/test-classes/features após o build.
Verifique pom.xml para plugins de execução/relatório (Cucumber, Surefire, etc.).

### 👤 Autor
Francisco George
Analista de Qualidade / QA Automation
