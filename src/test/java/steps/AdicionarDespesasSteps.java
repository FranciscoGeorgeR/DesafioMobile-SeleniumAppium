package steps;

import static utils.Utils.driver;

import cucumber.api.PendingException;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import pageObjects.AdicionarDespesasPage;

public class AdicionarDespesasSteps {

	AdicionarDespesasPage adicionar = new AdicionarDespesasPage(driver);

	@Dado("^que o usuario acesse a pagina principal do App$")
	public void queOUsuarioAcesseAPaginaPrincipalDoApp() throws Throwable {
		adicionar.paginaPrincipalApp();
	}

	@Quando("clicar no botao adicionar")
	public void clicarNoBotaoAdicionar() throws Exception {
		adicionar.clicarBotaoAdicionar();
		adicionar.botaoPassoPasso();
	}

	@E("^inserir o valor \"([^\"]*)\"$")
	public void inserirOValor(String arg1) throws Throwable {
		adicionar.PreencherValorDespesas(arg1);
	}

	@Quando("selecionar um icone transporte para categoria")
	public void selecionarUmIconeTransporteParaCategoria() throws Exception {
		adicionar.clicarCategoriaTransporte();
	}

	@Quando("adicionar comentario {string}")
	public void adicionarComentario(String string) throws Exception {
		Thread.sleep(2000);
		adicionar.preencherComentario(string);
		Thread.sleep(2000);
		adicionar.clicarCategoriaTransporte();
		Thread.sleep(2000);
	}

	@Entao("^clicar botao adicionar\\.$")
	public void clicarBotaoAdicionar() throws Throwable {
		Thread.sleep(2000);
		adicionar.clicarBotaoAdicionarFinalizar();
	}

}
