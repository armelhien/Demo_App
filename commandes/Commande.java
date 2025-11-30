package commandes;

public class Commande {
    private String nomPlat;
    private double prix;
    
	public Commande(String nomPlat, double prix) {
		this.nomPlat = nomPlat;
		this.prix = prix;
	}
	
	public String getNomPlat() {
		return nomPlat;
	}
	public double getPrix() {
		return prix;
	}
	
	@Override
	
	public String toString() {
		return nomPlat + "-Prix :" + prix+ "FCFA";
	}
	
}
