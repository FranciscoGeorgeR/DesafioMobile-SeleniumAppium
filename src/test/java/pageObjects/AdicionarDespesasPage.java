package pageObjects;

import org.omg.CORBA.PRIVATE_MEMBER;
import org.openqa.selenium.support.PageFactory;

import com.sun.jmx.snmp.tasks.ThreadService;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import utils.Utils;

public class AdicionarDespesasPage {

	GestorPage Logar = new GestorPage(Utils.driver);

	public AdicionarDespesasPage(AppiumDriver<?> driver) {
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}

	@AndroidFindBy(xpath = "//android.widget.Button[@index='5']")
	private MobileElement btnAdicionar;

	@AndroidFindBy(xpath = "//android.widget.ImageView[@index='0']")
	private MobileElement botaoPasso;

	@AndroidFindBy(xpath = "//android.widget.EditText[@index='0']")
	private MobileElement valorDespesa;

	@AndroidFindBy(xpath = "//android.widget.ImageView[@index='0']")
	private MobileElement CategoriaTransporte;

	@AndroidFindBy(xpath = "//android.widget.EditText[@text='Comment']")
	private MobileElement comentario;

	@AndroidFindBy(accessibility = "Add")
	private MobileElement btnAddDespesas;

	public void clicarBotaoAdicionar() throws Exception {
		Thread.sleep(1000);
		btnAdicionar.click();
		Thread.sleep(1000);
	}

	public void botaoPassoPasso() throws Exception {
		Thread.sleep(1000);
		botaoPasso.click();
		botaoPasso.click();
		botaoPasso.click();
		botaoPasso.click();
		botaoPasso.click();
		botaoPasso.click();
		botaoPasso.click();
		botaoPasso.click();
		botaoPasso.click();
		botaoPasso.click();

	}

	public void PreencherValorDespesas(String valor) throws Exception {
		Utils.inputTextAppiumCommand(valorDespesa, valor);
		Thread.sleep(500);
	}

	public void clicarCategoriaTransporte() throws Exception {
		CategoriaTransporte.click();
		Thread.sleep(500);
	}

	public void preencherComentario(String comentar) {
		Utils.inputTextAppiumCommand(comentario, comentar);
	}

	public void clicarBotaoAdicionarFinalizar() {
		btnAddDespesas.click();
	}

	public void paginaPrincipalApp() throws Exception {
		Logar.AppPaginaPrincipal();
	}
}
