public class Main{
	
	    public static void main(String[] args) {

	        // Création de quelques produits
	        Produit p1 = new Produit(1, "chemise", 10.5f);
	        Produit p2 = new Produit(2, "cravate", 5.0f);
	        Produit p3 = new Produit(3, "pantalon", 20.0f);

	        // Création d'une commande
	        Commande c1 = new Commande(100, "05/02/2026");

	        // Ajout des produits dans la commande
	        c1.ajouterProduit(p1);
	        c1.ajouterProduit(p2);
	        c1.ajouterProduit(p3);
	        
	        String details = c1.toString();
	        System.out.println(details);
	       
	    }
	
}