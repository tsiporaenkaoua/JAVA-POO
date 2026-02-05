import java.util.ArrayList;

public class Commande {
	private int idCommande;
	private String dateCommande;
	private ArrayList<Produit> lesProduits;
	
	public Commande(int idCommande, String dateCommande) {
		this.idCommande = idCommande;
		this.dateCommande = dateCommande;
		this.lesProduits = new ArrayList<>(); //INITIALISER LA LISTE TRES IMPORTANT
	}
	
	public void ajouterProduit(Produit p) {
		lesProduits.add(p);
	}
	
	public int nbProduits() {
		return lesProduits.size();
	}
	
	public float montantTotal(){
		float total = 0;
		for(Produit p : lesProduits) {
			total += p.getPrix();
		}
		return total;
	}
	
	public String toString() {
		float montantTot = montantTotal();
		return(idCommande + ";" + dateCommande + ";" + montantTot + ";" + lesProduits);
	}
	
	

}