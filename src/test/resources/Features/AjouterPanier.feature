Feature: Ajouter au panier 
Scenario: User ajouter un produit au panier 
Given User est sur la page du produit qui affichée "Pc De Bureau Gamer By MSI Kira AMD Ryzen 7 8Go 500Go SSD Noir"
When User cliquer sur Ajouter au panier
And User accéder a la page de la caisse
Then User vérifier que le produit ajouter a la liste est "Pc De Bureau Gamer By MSI Kira AMD Ryzen 7 8Go 500Go SSD Noir"