package Bibliotheque_avancer;

public class Livre {
              
	private String titre;
	private String auteur;
	boolean estEmprunte;
	
	public Livre(String titre, String auteur) {           //constructeur
		this.titre = titre;                              //enregistrer le titre
		this.auteur = auteur;                           //enregidtrer l'auteur		
		this.estEmprunte = false;                      //enregistrer livre emprunter
	}
	
	public String getTitre() {
		return titre;
	}
	
	public String getAuteur() {
		return auteur;
	}
	
	public boolean getEstEmprunte() {
		return estEmprunte;
	}
	
	public void emprunter() {
		estEmprunte = true;                //Marquer le livre comme emprunter
	}
	
	public void retourner() {
		estEmprunte = false;              //Marquer le livre present
	}
	
	//Representation personnalisée d'un livre (utilisée lors de l'affichage)s
	@Override
	public String toString() {
		String statut = estEmprunte ? " (emprunté)" : "(disponible) ";
		return titre + "de "+ auteur + statut;
	}
		
}
