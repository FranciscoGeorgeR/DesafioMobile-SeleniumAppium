$(document).ready(function() {var formatter = new CucumberHTML.DOMFormatter($('.cucumber-report'));formatter.uri("file:src/test/resources/features/GestorOrcamento.feature");
formatter.feature({
  "name": "Gestor de Orcamento",
  "description": "",
  "keyword": "Funcionalidade",
  "tags": [
    {
      "name": "@End2End"
    }
  ]
});
formatter.scenario({
  "name": "Adicionar Renda",
  "description": "",
  "keyword": "Cenario",
  "tags": [
    {
      "name": "@End2End"
    },
    {
      "name": "@AdicionarRenda"
    }
  ]
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "que o usuario acesse a pagina principal do App",
  "keyword": "Dado "
});
formatter.match({
  "location": "AdicionarDespesasSteps.queOUsuarioAcesseAPaginaPrincipalDoApp()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "clicar em renda",
  "keyword": "Quando "
});
formatter.match({
  "location": "AdicionarRendaSteps.clicarEmRenda()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "clicar no botao adicionar",
  "keyword": "E "
});
formatter.match({
  "location": "AdicionarDespesasSteps.clicarNoBotaoAdicionar()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "inserir o valor \"1000\"",
  "keyword": "E "
});
formatter.match({
  "location": "AdicionarDespesasSteps.inserirOValor(String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "selecionar o icone interest para categoria",
  "keyword": "E "
});
formatter.match({
  "location": "AdicionarRendaSteps.selecionarOIconeInterestParaCategoria()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "adicionar comentario \"balanco\"",
  "keyword": "E "
});
formatter.match({
  "location": "AdicionarDespesasSteps.adicionarComentario(String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "clicar botao adicionar.",
  "keyword": "Entao "
});
formatter.match({
  "location": "AdicionarDespesasSteps.clicarBotaoAdicionar()"
});
formatter.result({
  "status": "passed"
});
});