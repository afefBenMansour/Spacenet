Feature: Home Page 
Scenario: Acceder au sous menu de la page home
Given Accéder a la page d accueil
When User survole la souris sur "Catégories" 
And User survole la souris sur le menu "Informatique" de la page d accueil et cliquer sur le submenu "PC Portable"
Then User redirigé vers la page de submenu "PC Portable"
