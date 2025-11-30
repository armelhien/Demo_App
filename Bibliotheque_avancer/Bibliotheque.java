package Bibliotheque_avancer;
import java.util.*;

public class Bibliotheque {

	
	private static List<Livre> livres = new ArrayList<>();                  //liste static pour stocker les livres
	
	public Bibliotheque() {                                          //constructeur qui initialise la liste des livres à vide
		livres = new ArrayList<>();                                       //Liste des livres dans la bibliothèque
	}
	
	public static void ajouterLivre(Livre livre) {
		livres.add(livre);                                              //ajoute d'objet livre à la liste
		System.out.println("Livre ajouté :"+livre.getTitre());         //message de confirmation à l'utilisateur
		
	}
	
	public static void  afficherLivre() {                            //Méthode pour afficher les livres
		if(livres.isEmpty()) {
			System.out.println("Aucun livre dans la bibliothèque.");
		}else {
			System.out.println("\n Liste des livres disponible dans la bibliothèque :");
			for(Livre l : livres) {                                  //parcours la liste des livres
				System.out.println("-"+livres);                     //appelle automatiquement toString() du livre 
			}
		}
	}
	
	public Livre chercherLivre(String titre) {                    //Methode pour rechercher un livre par son titre
		for(Livre l : livres) {                                  //parcourir la liste des livres
			if(l.getTitre().equalsIgnoreCase(titre)) {          //si le titre correspond ignoré la casse
				return l;                                      //livre trouvé
			}
		}
		return null;                                         //aucun livre trouvé
	}
	
	public void emprunterLivre(String titre) {          //Méthode pour emprunter un livre
		Livre l = chercherLivre(titre);                //créer un objet livre pour rechercher un livre par son titre
			if(l != null) {                           //s'il existe
				if(!l.getEstEmprunte()) {            //s'il n'est pas emprunté
					l.emprunter();                  //marquer livre comme emprunter
					System.out.println("Livre emprunté");
				}else {
					System.out.println("Ce livre est déjà emprunté.");
				}
			}else {
				System.out.println("Livre introuvable.");
			}		
	}
	
	public void retournerLivre(String titre) {                   //Méthode pour retourner un livre
		Livre l = chercherLivre(titre);                         //créer un objet livre pour rechercher un livre par son titre
		if(l != null) {                                        //s'il existe
			if(l.estEmprunte) {                               //s'il est emprunté
				l.retourner();                               //marquer livre comme retourner
				System.out.println("Lvre retourner.");
			}else {
				System.out.println("Ce livre n'était pas emprunté.");
			}
		}else {
			System.out.println("Livre introuvable");
		}
	}
		
	public void afficherStatistic() {
		int total = livres.size();
		int emprunte = 0;
		for(Livre l : livres) {
			if(l.getEstEmprunte()) emprunte++;
		}
		int disponible = total - emprunte;
		System.out.println("\n Statistiques de la bibliothèque :");
		System.out.println("Total de livres : "+total);
		System.out.println("Livre disponible :"+disponible);
		System.out.println("Livre empruntés :"+emprunte);
	}

	
}
