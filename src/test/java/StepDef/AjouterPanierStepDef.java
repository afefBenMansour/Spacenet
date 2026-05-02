package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Pages.AjouterPanier;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AjouterPanierStepDef {

	@Given("User est sur la page du produit qui affichée {string}")
	public void user_est_sur_la_page_du_produit_qui_affichée(String string) {
		 Config.driver = new ChromeDriver();
		  Config.maximize();
		  String url = "https://spacenet.tn/setup-gaming/58637-pc-de-bureau-gamer-amd-ryzen-7-8go-500go-ssd-noir.html";
		  Config.driver.get(url);
	}
	@When("User cliquer sur Ajouter au panier")
	public void user_cliquer_sur_ajouter_au_panier() {
	  AjouterPanier add = new AjouterPanier();
	  add.clickOnAdd();
	}
	@When("User accéder a la page de la caisse")
	public void user_accéder_a_la_page_de_la_caisse() {
		AjouterPanier add = new AjouterPanier();
		add.clickOnAcceptPopup();
	}

	@Then("User vérifier que le produit ajouter a la liste est {string}")
	public void user_vérifier_que_le_produit_ajouter_a_la_liste_est(String nomProduct) {
		AjouterPanier add = new AjouterPanier();
		add.verifPanier(nomProduct);
	}
}
