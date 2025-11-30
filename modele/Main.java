package com.mabase.modele;

public class Main {

	public static void main(String[] args) {
		Etudiant.ajouterEtudiant("Armel", 21);
		Etudiant.ajouterEtudiant("Aicha", 20);
		Etudiant.ajouterEtudiant("Alima" ,25);
		Etudiant.ajouterEtudiant("Karim", 18);
		Etudiant.ajouterEtudiant("Moussa", 22);
		
		//affichage initial
		System.out.println("Liste initiale :");
		Etudiant.afficherInfos();
		
		//recherche d'un étudiant
		System.out.println("\n Recherche de moussa");
		Etudiant e = Etudiant.rechercherEtudiant("Moussa");
		if(e != null) {
			e.afficher();
		} else {
			System.out.println("Etudiant introuvable !");
		}
		
		//modifier l'age de aicha
		System.out.println("\n Modification de l'âge de Aicha à 25 ans");
		boolean modif = Etudiant.modifierAge("Aicha", 25);
		if(modif) {
			System.out.println("Äge modifier avec succès");
		} else {
			System.out.println("Echec de la modification !");
		}
		
		//supprimer de Karim
		System.out.println("\n Suppression de karim");
		boolean supp = Etudiant.supprimerEtudiant("Karim");
		if(supp) {
			System.out.println("Karim a été supprimer");			
		} else {
			System.out.println("Echec de la suppression !");
		}
		
		//affichage de la liste final
		System.out.println("\n Liste finale :");
		Etudiant.afficherInfos();
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
