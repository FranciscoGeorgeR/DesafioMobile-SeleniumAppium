#language: pt
#encoding: UTF-8
@End2End
Funcionalidade: Gestor de Orcamento

  @PrimeiroAcesso
  Cenario: Realizar Primeiro acesso
    Dado que o usuario acesse a pagina inicial do App
    E clicar continuar sem criar uma conta
    E inserir no campo pesquisar moeda "brl"
    E clicar em proximo
    E inserir o saldo em conta "1000"
    E clicar em proximo
    Entao abrira a tela principal do App

  @AdicionarDespesa
  Cenario: Adicionar Despesa
    Dado que o usuario acesse a pagina principal do App
    Quando clicar no botao adicionar
    E inserir o valor "200"
    E selecionar um icone transporte para categoria
    E adicionar comentario "Gastar menos proximo mes"
    Entao clicar botao adicionar.

  @AdicionarRenda
  Cenario: Adicionar Renda
    Dado que o usuario acesse a pagina principal do App
    Quando clicar em renda
    E clicar no botao adicionar
    E inserir o valor "1000"
    E selecionar o icone interest para categoria
    E adicionar comentario "lucro"
    Entao clicar botao adicionar.
    
    @CriandoCategoria 
    Cenario: Criando Categoria
    Dado que o usuario acesse a pagina principal do App
    Quando clicar em renda
    E clicar no botao adicionar
    E inserir o valor "500"
    E selecionar o icone mais para categoria
    E selecionar o icone criar para categoria
    E informar no campo categoria nome "Tabacaria"
    E clicar no icone 
    E selecionar a cor 
    E clicar em adicionar.
    E adicionar comentario "Vendas de tabaco"
    Entao clicar botao adicionar.
    
    
    
    
    
    
    
    
    
