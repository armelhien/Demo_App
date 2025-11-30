package parking;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Iterator;

public class Vehicule {
     private String immat;
     private String marque;
     private static List<Vehicule> vehicule = new ArrayList<>();
	
	public Vehicule(String immat, String marque) {
		this.immat = immat;
		this.marque = marque;
	}
	
	public void setImmat(String immat) {
		this.immat = immat;
	}
	public String getImmat() {
		return immat;
	}
	public String getMarque() {
		return marque;
	}
	public static List<Vehicule> getVehicule(){
		return vehicule;
	}
	
	public void afficher() {
		System.out.println("Marque :"+marque+ ", Immatriculation :"+immat);
	}
	
	public static boolean ajouterVehicule(String immat, String marque) {
        for(Vehicule v : vehicule) {                  //parcourir la liste
        	if(v.getImmat().equalsIgnoreCase(immat)) {   //si un vehicule à dejà cette immatriculation
        		return false;                         //ne pas ajouter car dejà présent
        	}	
        }		
		Vehicule v = new Vehicule(immat, marque);      //créer un objet vehicule
		vehicule.add(v);                              //vehicule ajouté
		return true;                                 //vehicule ajouté avec succès
	}

	public static void afficherV() {
		if(vehicule.isEmpty()) {
			System.out.println("Aucun vehicule enrégistrer !");
		}else {
			System.out.println("Liste des vehicules :");
			for(Vehicule v : vehicule)
				v.afficher();
		}						
	}
	
	public static Vehicule rechercherVehi(String rechercherImmat) {
		for(Vehicule v : vehicule) {                         //parcourir la liste
			if(v.getImmat().equalsIgnoreCase(rechercherImmat)) {          //si le nom correspond
				v.afficher();                                //afficher les infos
				return v;                                    //return les infos
			}			
		}
		return null;                                       //vehicule non trouvé
	}
	
	public static boolean modifierImmat(String immatAncien, String immatNouvel) {       //methode pour modifier l'immatriculation
		Vehicule v = Vehicule.rechercherVehi(immatAncien);      //rechercher le vehicule à changer l'immatriculation
		if(v != null) {                                  //s'il existe
		    v.setImmat(immatNouvel);                     //modifier l'immatriculation
			return true;                                //immatriculation modifier avec succès
		}
		return false;                                //vehicule non trouvé
	}
	
	public static boolean supprimerVehicule(String immat) {
		Iterator<Vehicule> it = vehicule.iterator();         //supprimer vehicule sans erreur		
		while(it.hasNext()) {
			if(it.next().getImmat().equalsIgnoreCase(immat)) {     //si le nom correspond
				it.remove();                              //supprimer le
				return true;                             //vehicule supprimer avec succès
			}
		}
		return false;                                  //vehicule non trouvé
	}
      
	public static boolean trierParImmat() {           //methode pour trier par immatriculation
		if(vehicule.isEmpty()) return false;          //si il y a aucun vehicule, rien à trier
		vehicule.sort(Comparator.comparing(Vehicule::getImmat));   //trier alphabetique par immat
		return true;
	}
	
	
	public static boolean trierParMarque() {          //methode pour trier par marque
		if(vehicule.isEmpty()) return false;          //si il y a aucun vehicule, rien à trier
		vehicule.sort(Comparator.comparing(Vehicule::getMarque));      //trier alphabetique par marque
		return true;
	}
	
	
	
	
	
	
	
}
