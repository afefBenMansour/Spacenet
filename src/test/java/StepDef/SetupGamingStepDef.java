package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Pages.SetupGaming;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SetupGamingStepDef {
	@Given("User accéder a la page du Setup Gaming")
	public void user_accéder_a_la_page_du_setup_gaming() {
		  Config.driver = new ChromeDriver();
		  Config.maximize();
		  String url = "https://spacenet.tn/1390-setup-gaming";
		  Config.driver.get(url);
	}
	@When("User clique sur le produit {string}")
	public void user_clique_sur_le_produit(String nomProduct) {
	   SetupGaming p = new SetupGaming();
	   p.clickOnProduct(nomProduct);
	}

	@Then("User redirigé vers la page de produit {string}")
	public void user_redirigé_vers_la_page_de_produit(String nomProduct) {
		SetupGaming p = new SetupGaming();
		p.verifNomProduct(nomProduct);
	}
}
