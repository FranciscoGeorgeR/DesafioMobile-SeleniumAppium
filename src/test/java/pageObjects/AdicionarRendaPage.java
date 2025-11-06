package pageObjects;

import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import utils.Utils;

public class AdicionarRendaPage {
	
	GestorPage Lg = new GestorPage(Utils.driver);
	
	public AdicionarRendaPage(AppiumDriver<?> driver) {
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy (xpath ="//android.view.View[@index='4']")
	private MobileElement renda;
	
	@AndroidFindBy (xpath = "//android.widget.ImageView[@index='0']")
	private MobileElement categoriaRenda;
	
	
	
	public void clicarBotaoRenda () {
		renda.click();
	}
	
	public void clicarCategoriaInterest () {
		categoriaRenda.click();
	}
	
	
	
	
}
