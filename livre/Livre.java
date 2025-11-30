package livre;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.Iterator;

public class Livre {
    private String titre;
    private String auteur;
    private static List<Livre> livres = new ArrayList<>();
    
    public Livre(String titre, String auteur) {
    	this.titre = titre;                             //enregistré le titre
    	this.auteur = auteur;                          //enregistré l'auteur
    }
	
    public void setTitre(String titre) {
    	this.titre = titre;
    }
    public void setAuteur(String auteur) {
    	this.auteur = auteur;
    }
    
	public String getTitre() {
		return titre;
	}
	public String getAuteur() {
		return auteur;
	}
	
	public static List<Livre> getLivres(){
		return livres;
	}
	
	public void afficher() {                                                  //methode pour afficher un livre
		System.out.println("Titre :"+titre+ ", Auteur :"+auteur);            //afficher les infos du livre
	}
	
	public static boolean ajouterLivres(String titre, String auteur) {      //méthode pour ajouter un livre
		for(Livre l : livres)  {                             //parcour la liste
			if(l.getTitre().equalsIgnoreCase(titre)) {      //Si un livre à dejà ce titre(insensible au casse)
				return false;                      //Ne pas ajouter, livre deja present
			}
		}
		Livre l = new Livre(titre, auteur);     //créer un objet livre
		livres.add(l);                         //ajouter un        livre dans la liste
		return true;                          //livre ajouter avec succès
	}
	
	
	public static void afficherTous() {            //methode pour afficher tous les livres
		if(livres.isEmpty()) {                    //si la liste est vide
			System.out.println("Aucun livre enregistré.");
		}
		else {
			System.out.println("Liste des livres :");
			for(Livre l : livres)                         //lister les livres
				l.afficher();                             //afficher les livres
		}
		
	}
	
	public static Livre rechercherLivres(String rechercherLivre) {               //methode pour rechercher un livre
		for(Livre l : livres) {                                              //lister les livres
			if(l.getTitre().equalsIgnoreCase(rechercherLivre)) {                  //si le nom correspond
				return l;                                           //afficher le livre rechercher
			}			
		}
		return null;                                    //aucun livre trouvé
	}
	
	public static boolean modifierLivre(String titre, String auteur) {
		Livre l = Livre.rechercherLivres(titre);
		if(l != null) {
			l.setTitre(titre);
			l.setAuteur(auteur);
			return true;
		}
		return false;
	}
	
	public static boolean supprimerLivre(String titre) {        //méthode pour supprimer un livre par son titre
		Iterator<Livre> it = livres.iterator();              //Creation d'un iterateur pour supprimer sans erreur
		while(it.hasNext()) {
			if(it.next().getTitre().equalsIgnoreCase(titre)) {   //si ltitre correspond
				it.remove();               //supprimer le livre de la liste
				return true;               //suppression reuissi
			}		
		}
		return false;                    //livre non trouvé
	}	
	
	
	
	  public static boolean trierParTitre() {        // Méthode pour trier les livres par titre
		  if(livres.isEmpty())  return false;        //si aucun livre; rien à trier
		  livres.sort(Comparator.comparing(Livre::getTitre));         //trie alphabétique par titre
		  return true;
	  }
	
	  public static boolean trierParAuteur() {      //methode pour trier par auteur
		  if(livres.isEmpty())  return false;       //si aucun livre; rien à trier
		  livres.sort(Comparator.comparing(Livre::getAuteur));      // //trie alphabétique par auteur
		  return true;
	  }
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
