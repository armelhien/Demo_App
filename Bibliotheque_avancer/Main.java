package Bibliotheque_avancer;
import java.util.*;

public class Main {
      
	public static int lireEntier(Scanner sc) {
		while(!sc.hasNextInt()) {
			System.out.println("Entrez un chiffre !");
			sc.nextLine();
		}
		int val = sc.nextInt();
		return val;
	}
	
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int choix = -1;
		
		Bibliotheque bibliotheque = new Bibliotheque();
		
		System.out.println("===========BIENVENUE A LA BIBLIOTHEQUE=========== ");
		
		do {
			System.out.println("\n1. Voir les livres disponible");
			System.out.println("2. Ajouter un livre");
			System.out.println("3. Emprunter un livre");
			System.out.println("4. Retourner un livre");
			System.out.println("5. Voir les livres empruntés");
			System.out.println("6. Voir les statistiques");
			System.out.println("7. Quitter");
			System.out.println("Votre choix :");
			
			choix = lireEntier(sc);
			sc.nextLine();
			
			switch(choix) {
			case 1 :
			
				Bibliotheque.afficherLivre();
				break;
				
			case 2 :
				System.out.println("Titre du livre :");
				String titre = sc.nextLine();
				System.out.println("Auteur du livre :");
				String auteur =sc.nextLine();
				bibliotheque.ajouterLivre(new Livre(titre,auteur));
				break;
				
			case 3 :
				 System.out.print("Titre du livre à emprunter : ");
                 String titreEmprunt = sc.nextLine();
                 bibliotheque.emprunterLivre(titreEmprunt);
                 break;
             case 4:
                 System.out.print("Titre du livre à retourner : ");
                 String titreRetour = sc.nextLine();
                 bibliotheque.retournerLivre(titreRetour);
                 break;
             //case 5:
              //   bibliotheque.afficherEmprunterLivre();
              //   break;
             case 6:
                 bibliotheque.afficherStatistic();
                 break;
             case 7:
                 System.out.println("👋 Merci d'avoir utilisé la bibliothèque !");
                 break;
             default:
                 System.out.println("❌ Choix invalide. Veuillez réessayer.");
				
	      }			
	
	   }while(choix != 7);
		
	}

}
