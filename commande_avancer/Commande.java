package commande_avancer;
import java.time.LocalDateTime;                       // Importation de la classe pour gérer la date et l’heure locales
import java.time.format.DateTimeFormatter;            // Importation de la classe pour formater la date et l’heure

public class Commande {
    private String nomPlat;                             //nom du plat à commander
    private double prix;                               //prix du plat
    private LocalDateTime dateHeure;                  //date et heure auquelles la commande a été passé
	
	public Commande(String nomPlat, double prix) {  //constructeur       
		this.nomPlat = nomPlat;                    //enregistrer le nom du plat
		this.prix = prix;                         //enregistrer le prix du plat
		this.dateHeure = LocalDateTime.now();    //date et heure actuelle
	}
	
	public String getNomPlat() {
		return nomPlat;
	}
	public double getPrix() {
		return prix;
	}
	public String getDateHeure() {                                 //Methode pour obtenir la date et l'heure de la commande au format lisible 
		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");    //format personnaliser
		return dateHeure.format(format);                         //retourne la date/heure formater
	}
	
	//affichage personnalisé
	@Override                                                 //Annotation indiquant qu'on redefinit la méthode toString() herité de l'objet
	public String toString() {                               // Méthode pour afficher les informations complètes de la commande
		return nomPlat + "-Prix : "+prix+ "F- Commandé le : "+getDateHeure();           // Chaîne retournée lors de l’affichage
	}
	
}
