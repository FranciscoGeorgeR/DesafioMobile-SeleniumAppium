package steps;

import io.cucumber.java.pt.Quando;
import pageObjects.CriandoCategoriaPage;
import utils.Utils;

public class CriandoCategoriaSteps {

	CriandoCategoriaPage cr = new CriandoCategoriaPage(Utils.driver);
	
	@Quando("selecionar o icone mais para categoria")
	public void selecionarOIconeMaisParaCategoria() throws Exception {
	    cr.clicarBotaoMais();
	}

	@Quando("selecionar o icone criar para categoria")
	public void selecionarOIconeCriarParaCategoria() throws Exception {
	    cr.clicarBotaoCriar();
	}

	@Quando("informar no campo categoria nome {string}")
	public void informarNoCampoCategoriaNome(String string) throws Exception {
	    cr.clicarBotaoNome(string);
	}

	@Quando("clicar no icone")
	public void clicarNoIcone() throws Exception {
	    cr.clicarBotaoIcone();
	}

	@Quando("selecionar a cor")
	public void selecionarACor() throws Exception {
	    cr.clicarBotaoCor();
	}

	@Quando("clicar em adicionar.")
	public void clicarEmAdicionar() throws Exception {
	    cr.clicarBotaoAdd();
	}
	
	
}
