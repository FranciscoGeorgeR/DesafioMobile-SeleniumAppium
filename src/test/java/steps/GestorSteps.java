package steps;

import static utils.Utils.driver;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import pageObjects.GestorPage;
import utils.Utils;

public class GestorSteps {

	GestorPage acessar = new GestorPage(driver);

	
	@Dado("^que o usuario acesse a pagina inicial do App$")
	public void queOUsuarioAcesseAPaginaInicialDoApp() throws Throwable {
		acessar.clicarBotaoContinuar();
	}
	

	@Dado("clicar continuar sem criar uma conta")
	public void clicarContinuarSemCriarUmaConta() throws Exception {
		acessar.clicarBotaoComecar();
	}

	@Dado("inserir no campo pesquisar moeda {string}")
	public void inserirNoCampoPesquisarMoeda(String string) throws Exception {
		acessar.preencherCampoBuscar(string);
		// acessar.preencherReal(string);
	}

	@Dado("clicar em proximo")
	public void clicarEmProximo() throws Exception {
		acessar.clicarBotaoProximo();
	}

	@E("^inserir o saldo em conta \"([^\"]*)\"$")
	public void inserirOSaldoEmConta(String arg1) throws Throwable {
		acessar.preencherCampoSaldo(arg1);
		
	}

	@Entao("abrira a tela principal do App")
	public void abriraATelaPrincipalDoApp() {
		acessar.clicarMenu();
	}

	

}
