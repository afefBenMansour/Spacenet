package Pages;

import java.time.Duration;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import Helper.Config;

public class SetupGaming {
@FindBy(xpath="/html/body/main/section/div[4]/div/div[2]/section/section/div[3]/div/div/div[1]/div/div/div/div[2]/h2/a")
List<WebElement> listProducts;


@FindBy(xpath="/html/body/main/section/div[2]/div[1]/section/div[1]/div[2]/h1")
WebElement verifNomProduct;


public SetupGaming() {
	PageFactory.initElements(Config.driver, this);
}
public void clickOnProduct(String nomProduct) {
	
	try {
		for(WebElement product:listProducts) {
			if(product.getText().contains(nomProduct)) {
				product.click();
			}
			
		}
	}catch (Exception e) {
		// TODO: handle exception
	}
}
public void verifNomProduct(String nomProduct) {
	 WebDriverWait wait = new WebDriverWait(Config.driver, Duration.ofSeconds(10));
	 Assert.assertEquals(nomProduct.toLowerCase(), verifNomProduct.getText().toLowerCase());
}
}
