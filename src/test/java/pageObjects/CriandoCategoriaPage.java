package pageObjects;

import java.util.List;

import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import utils.Utils;

public class CriandoCategoriaPage {

	
	public CriandoCategoriaPage(AppiumDriver<?> driver) {
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	
	@AndroidFindBy (accessibility = "More")
	private MobileElement btnMais;
	
	@AndroidFindBy (accessibility = "Create")
	private MobileElement btnCriar;
	
	
	@AndroidFindBy (xpath = "//android.widget.EditText[@index='1']")
	private MobileElement btnNome;
	
	
	@AndroidFindBy (xpath = "//android.widget.ImageView[@index='7']")
	private MobileElement btnIcone;
	
	
	@AndroidFindBy (xpath = "//android.view.View[@index='9']")
	private List<MobileElement> btnCor;
	
	@AndroidFindBy(accessibility = "Add")
	private MobileElement btnAdd;
	
	
	public void clicarBotaoMais () throws Exception {
		btnMais.click();
		Thread.sleep(2000);
	}
	
	public void clicarBotaoCriar () throws Exception {
		btnCriar.click();
		Thread.sleep(1000);
	}
	
	public void clicarBotaoNome (String nome) throws Exception {
		btnNome.click();
		Utils.inputTextAppiumCommand(btnNome,nome);
		Thread.sleep(2000);
	}
	
	public void clicarBotaoIcone () throws Exception {
		btnIcone.click();
		Thread.sleep(1000);
	}
	
	public void clicarBotaoCor () throws Exception {
		btnCor.get(0).click();
		Thread.sleep(1000);
	}
	
	public void clicarBotaoAdd () throws Exception {
		btnAdd.click();
		Thread.sleep(1000);
	}
}
