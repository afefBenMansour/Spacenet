package Pages;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class HomePage {
@FindBy(xpath="/html/body/main/header/div[2]/div/div[2]/div/div/div[1]/div/div/span")
WebElement categorie;

@FindBy (xpath="/html/body/main/header/div[2]/div/div[2]/div/div/div[1]/div/nav/div[2]/ul/li/a") 
List<WebElement> menusCategories;
@FindBy (xpath="/html/body/main/header/div[2]/div/div[2]/div/div/div[1]/div/nav/div[2]/ul/li[1]/div/ul/li[1]/div/ul/li/a/span") 
List<WebElement> SubmenusCategories;

@FindBy(xpath="/html/body/main/section/div[4]/div/h2")
WebElement verifSubmenu;




public HomePage() {
	PageFactory.initElements(Config.driver, this);
}
public void hoverOnMenu(String menuTitle) {
	Actions action = new Actions(Config.driver);
	action.moveToElement(categorie).perform();
    }
public void mouseHoverOnMenusCategories(String menuTitle , String subTitle) {
	Actions action = new Actions(Config.driver);
	
	try {
	for(WebElement listMenuCategorie:menusCategories) {
		
		if(listMenuCategorie.getText().contains(menuTitle)) {
			action.moveToElement(listMenuCategorie).perform();
			for(WebElement subMenu:SubmenusCategories) {
				System.out.println(subMenu.getText());
				if(subMenu.getText().contains(subTitle)) {
					subMenu.click();
				}
			}
		}
		
	}
	}catch (Exception e) {
		// TODO: handle exception
	}
	
}


public void verifTitle(String subTitle) {
	Assert.assertEquals(subTitle, verifSubmenu.getText());
}



}
