package Pages;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import Helper.Config;

public class AjouterPanier {
@FindBy(xpath="/html/body/main/section/div[2]/div[1]/section/div[1]/div[2]/div[5]/div[1]/form/div[2]/div[1]/div[2]/button/span")
WebElement btnAdd;

@FindBy(xpath="/html/body/div[15]/div/div/div[2]/div/div[2]/div/div/a")
WebElement btnAccept;

@FindBy(xpath="/html/body/main/section/div[2]/div/section/div/div[1]/div[1]/div[2]/ul/li/div/div[2]/div[1]/a")
WebElement verifPanier;


public AjouterPanier() {
	PageFactory.initElements(Config.driver, this);
}
public void clickOnAdd() {
	
	btnAdd.click();
}

public void clickOnAcceptPopup() {
	Config.attente(10);
	btnAccept.click();
}

public void verifPanier(String nomProduct) {
	 WebDriverWait wait = new WebDriverWait(Config.driver, Duration.ofSeconds(10));
	Assert.assertEquals(nomProduct.toLowerCase(), verifPanier.getText().toLowerCase());
}
}
