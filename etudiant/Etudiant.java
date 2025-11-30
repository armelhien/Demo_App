package etudiant;
import java.util.ArrayList;

public class Etudiant {
     private String nom;
     private int age;
     private static ArrayList<Etudiant> etudiant = new ArrayList<>();
	
     
     public Etudiant(String nom, int age) {
    	 this.nom = nom;
    	 this.age = age;
     }
     
     
     public void setAge(int age) {
    	 this.age = age;
     } 
	public String getNom() {
		return nom;
	}
	public int getAge() {
		return age;
	}
	

	public void afficher() {
		System.out.println("Nom :"+nom+ ", Age :"+age);
	}
	
	
	public static void ajouterEtudiant(String nom, int age) {
		Etudiant e = new Etudiant(nom, age);         //creation d'un nouvel étudiant
		etudiant.add(e);                           //ajouter à la liste
	}
	
	
	 public static void afficherTous() {
		 for(Etudiant e :etudiant)                //parcour la liste
		 e.afficher();                          //afficher chaque étudiant
	 }
	 
	
	public static Etudiant rechercherEtudiant(String rechercherNom) {
		for(Etudiant e : etudiant) {                                      //parcour la liste
			if(e.getNom().equalsIgnoreCase(rechercherNom)) {                //si le nom correspond
				return e;                                         //retourne l'etudiant trouvé
		  }
	   }
		return null;               //aucun etudiant trouvé
   }	
	
	
	public static boolean modifierAge(String nom, int age) {
		Etudiant e = rechercherEtudiant(nom);                           //recherche de l'étudiant
		if(e != null) {                                     //s'il est trouvé
			e.setAge(age);
			return true;                               //succès
		}
		return false;                     //échec
	}
	
	
	public static boolean supprimerEtudiant(String nom) {
		Etudiant e = rechercherEtudiant(nom);                    //recherche de l'étudiant 
		if(e != null) {                                  //s'il est trouvé
			etudiant.remove(e);                         //supprimer le
			return true;                         //succès
		}
		return false;                            //echec
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
