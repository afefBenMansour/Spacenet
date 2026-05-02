package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageStepDef {

@Given("Accéder a la page d accueil")
public void accéder_a_la_page_d_accueil() {
	  Config.driver = new ChromeDriver();
	  Config.maximize();
	  String url = "https://spacenet.tn/";
	  Config.driver.get(url);
}
@When("User survole la souris sur {string}")
public void user_survole_la_souris_sur(String categorie) {
	 HomePage page = new HomePage();
	 page.hoverOnMenu(categorie);
}

@When("User survole la souris sur le menu {string} de la page d accueil et cliquer sur le submenu {string}")
public void user_survole_la_souris_sur_le_menu_de_la_page_d_accueil_et_cliquer_sur_le_submenu(String menuTitleCategorie, String subTitleCategorie) {
   HomePage page = new HomePage();
   page.mouseHoverOnMenusCategories(menuTitleCategorie, subTitleCategorie);
   
}

@Then("User redirigé vers la page de submenu {string}")
public void user_redirigé_vers_la_page_de_submenu(String nomProduit) {
   HomePage page = new HomePage();
   page.verifTitle(nomProduit);
}
}
