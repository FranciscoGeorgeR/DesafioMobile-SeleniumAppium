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
  "name": "Realizar Primeiro acesso",
  "description": "",
  "keyword": "Cenario",
  "tags": [
    {
      "name": "@End2End"
    },
    {
      "name": "@PrimeiroAcesso"
    }
  ]
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "que o usuario acesse a pagina inicial do App",
  "keyword": "Dado "
});
formatter.match({
  "location": "GestorSteps.queOUsuarioAcesseAPaginaInicialDoApp()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "clicar continuar sem criar uma conta",
  "keyword": "E "
});
formatter.match({
  "location": "GestorSteps.clicarContinuarSemCriarUmaConta()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "inserir no campo pesquisar moeda \"brl\"",
  "keyword": "E "
});
formatter.match({
  "location": "GestorSteps.inserirNoCampoPesquisarMoeda(String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "clicar em proximo",
  "keyword": "E "
});
formatter.match({
  "location": "GestorSteps.clicarEmProximo()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "inserir o saldo em conta \"1000\"",
  "keyword": "E "
});
formatter.match({
  "location": "GestorSteps.inserirOSaldoEmConta(String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "clicar em proximo",
  "keyword": "E "
});
formatter.match({
  "location": "GestorSteps.clicarEmProximo()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "abrira a tela principal do App",
  "keyword": "Entao "
});
formatter.match({
  "location": "GestorSteps.abriraATelaPrincipalDoApp()"
});
formatter.result({
  "status": "passed"
});
formatter.embedding("image/png", "embedded0.png", null);
formatter.after({
  "status": "passed"
});
formatter.scenario({
  "name": "Adicionar Despesa",
  "description": "",
  "keyword": "Cenario",
  "tags": [
    {
      "name": "@End2End"
    },
    {
      "name": "@AdicionarDespesa"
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
  "name": "clicar no botao adicionar",
  "keyword": "Quando "
});
formatter.match({
  "location": "AdicionarDespesasSteps.clicarNoBotaoAdicionar()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "inserir o valor \"200\"",
  "keyword": "E "
});
formatter.match({
  "location": "AdicionarDespesasSteps.inserirOValor(String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "selecionar um icone transporte para categoria",
  "keyword": "E "
});
formatter.match({
  "location": "AdicionarDespesasSteps.selecionarUmIconeTransporteParaCategoria()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "adicionar comentario \"Gastar menos proximo mes\"",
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
formatter.embedding("image/png", "embedded1.png", null);
formatter.after({
  "status": "passed"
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
  "name": "adicionar comentario \"lucro\"",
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
formatter.embedding("image/png", "embedded2.png", null);
formatter.after({
  "status": "passed"
});
formatter.scenario({
  "name": "Criando Categoria",
  "description": "",
  "keyword": "Cenario",
  "tags": [
    {
      "name": "@End2End"
    },
    {
      "name": "@CriandoCategoria"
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
  "name": "inserir o valor \"500\"",
  "keyword": "E "
});
formatter.match({
  "location": "AdicionarDespesasSteps.inserirOValor(String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "selecionar o icone mais para categoria",
  "keyword": "E "
});
formatter.match({
  "location": "CriandoCategoriaSteps.selecionarOIconeMaisParaCategoria()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "selecionar o icone criar para categoria",
  "keyword": "E "
});
formatter.match({
  "location": "CriandoCategoriaSteps.selecionarOIconeCriarParaCategoria()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "informar no campo categoria nome \"Tabacaria\"",
  "keyword": "E "
});
formatter.match({
  "location": "CriandoCategoriaSteps.informarNoCampoCategoriaNome(String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "clicar no icone",
  "keyword": "E "
});
formatter.match({
  "location": "CriandoCategoriaSteps.clicarNoIcone()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "selecionar a cor",
  "keyword": "E "
});
formatter.match({
  "location": "CriandoCategoriaSteps.selecionarACor()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "clicar em adicionar.",
  "keyword": "E "
});
formatter.match({
  "location": "CriandoCategoriaSteps.clicarEmAdicionar()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "adicionar comentario \"Vendas de tabaco\"",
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
formatter.embedding("image/png", "embedded3.png", null);
formatter.after({
  "status": "passed"
});
});