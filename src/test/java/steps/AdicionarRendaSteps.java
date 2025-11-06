package steps;

import io.cucumber.java.pt.Quando;
import pageObjects.AdicionarRendaPage;
import utils.Utils;

public class AdicionarRendaSteps {

	AdicionarRendaPage rd = new AdicionarRendaPage(Utils.driver);
	
	
	@Quando("clicar em renda")
	public void clicarEmRenda() {
	    rd.clicarBotaoRenda();
	}

	@Quando("clicar em adicionar")
	public void clicarEmAdicionar() {
	    
	}

	@Quando("selecionar o icone interest para categoria")
	public void selecionarOIconeInterestParaCategoria() {
	    rd.clicarCategoriaInterest();
	}
}
