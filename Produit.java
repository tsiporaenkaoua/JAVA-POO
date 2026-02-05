
public class Produit {
	
	private int idProduit;
	private String nom;
	private float prix;
	
	public Produit(int idProduit, String nom, float prix) {
		this.idProduit = idProduit;
		this.nom = nom;
		this.prix = prix;
	}
	
	public int getIdProduit() {
		return idProduit;
	}
	
	public String getNom() {
		return nom;
	}
	
	public float getPrix() {
		return prix;
	}

	public String toString() {
		return (idProduit + ";"+ nom + ";" + prix);
	}
}
