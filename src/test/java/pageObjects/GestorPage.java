package pageObjects;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import utils.Utils;
import utils.Utils.*;

public class GestorPage {
	public GestorPage(AppiumDriver<?> driver) {
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}

	@AndroidFindBy(accessibility = "Continue without creating an account")
	private MobileElement btncontinuar;

	@AndroidFindBy(accessibility = "Start")
	private MobileElement btncomecar;

	@AndroidFindBy(xpath = "//android.widget.EditText[@text='Search']")
	private MobileElement campoBuscar;
//""
	@AndroidFindBy(xpath = "Brazilian Real\r\n" + 
			"BRL")
	private MobileElement selecionarReal;
	
	@AndroidFindBy(xpath = "//android.view.View[@index=0]")
	private MobileElement campoReal;
	
//	@AndroidFindBy (accessibility = "Brazilian Real BRL")
//	private MobileElement selecionarReal;

	@AndroidFindBy(accessibility = "Next")
	private MobileElement btnproximo;

	@AndroidFindBy(xpath = "//android.widget.EditText[@index='2']")
	private MobileElement campoSaldo;

	@AndroidFindBy(accessibility = "There were no expenses in this week")
	private MobileElement campoConfirmar;

	public void clicarBotaoContinuar() throws Exception {
		btncontinuar.click();
		Thread.sleep(1000);
	}

	public void clicarBotaoComecar() throws Exception {
		btncomecar.click();
		Thread.sleep(1000);
	}

	public void preencherCampoBuscar(String real) throws Exception {
		Utils.inputTextAppiumCommand(campoBuscar, real);
		clicarNoReal();

	}
	
	public void clicarNoReal () throws Exception {
		campoReal.click();
		Thread.sleep(1000);
	}

	public void clicarBotaoProximo() throws Exception {
		btnproximo.click();
		Thread.sleep(1000);
	}

	public void preencherCampoSaldo(String saldo) throws Exception {
		Utils.inputTextAppiumCommand(campoSaldo, saldo);

		Thread.sleep(1000);

	}

	public void clicarMenu() {
		assertTrue(campoConfirmar.isDisplayed());
	}

	public void AppPaginaPrincipal () throws Exception { 
		btncontinuar.click();
		btncomecar.click();
		String real = "brl";
		Utils.inputTextAppiumCommand(campoBuscar, real);
		clicarNoReal(); 
		btnproximo.click();
		String saldo= "3000";
		Utils.inputTextAppiumCommand(campoSaldo, saldo);
		btnproximo.click();
		assertTrue(campoConfirmar.isDisplayed());
		
	}
	
	
}
