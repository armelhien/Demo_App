package livre;
import java.util.Scanner;

public class GestionLivres {
	public static int lireEntier(Scanner sc) {
		  while(!sc.hasNextInt()) {     //verifier que l'entrer est un nombre
			  System.out.println("Entrez un chiffre !");
			  sc.next();      //ignore l'entrée invalide
		  }
		  int val = sc.nextInt();
		  sc.nextLine();
		  return val;
	  }
	
	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);
		  int choix;
		  
		  while(true) {
			  System.out.println("===========GESTION DES LIVRES===========");
			  System.out.println("1.Ajouter un livre");
			  System.out.println("2.Afficher tous les livres");
			  System.out.println("3.Rechercher un livre");
			  System.out.println("4.Trier les livres");
			  System.out.println("5.Modifier le titre et l'auteur d'un livre");
			  System.out.println("6.Supprimer un livre par son titre");
			  System.out.println("7.Quitter");
			  System.out.println("Votre choix :");
			  
			  
			 
			  
			  choix= lireEntier(sc);
			  
			  		  
			  switch(choix) {
			  			  
			  case 1 :
				  //Ajouter un livre
				  System.out.println("Titre :");
				  String titre = sc.nextLine();			   
				  System.out.println("Auteur :");
				  String auteur = sc.nextLine();
				  boolean ajoute = Livre.ajouterLivres(titre, auteur);    //appel de la méthode pour ajouter un livrre
				  System.out.println("Livre ajouté !");
				  break;
				  
				  
			  case 2 :
				  //Afficher tous les livres
				 Livre.afficherTous();  //appel directe de la methode afficher 
				  
				  break;
			  
			  case 3 :
				  //Rechercher un livre
				  System.out.println("Rechercher un livre par son titre");
				  String titreRecher = sc.nextLine();
				  Livre trouve = Livre.rechercherLivres(titreRecher);    //recherche du livre
				  if(trouve != null) {        //s'il existe
					  System.out.println("Livre touvé !");
					  trouve.afficher();    //affiche le livre
				  }else {
					  System.out.println("Livre non touvé !");
				  }
				  break;
			  
			  case 4 :
				  //trier les livres par titre ou par auteur
				  System.out.println("1.Trier par titre");
				  System.out.println("2.Trier par auteur");
				  int critere = lireEntier(sc);				  
				  if(critere == 1) {
					  if(Livre.trierParTitre()) {
						  System.out.println("Liste des titre !");  
						for(Livre l : Livre.getLivres()) {
							System.out.println("-"+l.getLivres());
						}
					  }else {
						  System.out.println("Aucun livre à trier.");
					  }
					  
				  }else if(critere == 2) {
					  if(Livre.trierParAuteur()) {
						  System.out.println("Lste des auteur !");
						  for(Livre l : Livre.getLivres()) {
							  System.out.println("-"+l.getLivres());
						  }
					  }else {
						  System.out.println( "Aucun livre à trier.");
					  }
					  
				  }else {
					  System.out.println("Choix invalide !");
				  }
				  break;
				  
			  case 5 :
				  //modifier le titre ou l'auteur d'un livre
				  System.out.println("Ancien titre");
				  String ancienTitre = sc.nextLine();
				  System.out.println("Nouvel titre");
				  String nouvelTitre = sc.nextLine();
				  System.out.println("Ancien Auteur");
				  String ancienAuteur = sc.nextLine();
				  System.out.println("Nouvel Auteur");
				  String nouvelAuteur = sc.nextLine();
				  boolean modif = Livre.modifierLivre(nouvelTitre, nouvelAuteur);
				  if(modif) {
					  System.out.println("livre modifier avec succès !");
				  }else {
					  System.out.println("livre non trouvé !");
				  }
				  break;
				  
			  case 6 :
				  //supprimer un livre
				  System.out.println("titre du livre à supprimer !");
				  String titreSup = sc.nextLine();
				  boolean sup = Livre.supprimerLivre(titreSup);
				  System.out.println(sup ? "livre supprimé !" : "livre non trouvé !");
				  break;
				  
			  case 7 :
				  //quitter
				  System.out.println("Merci d'avoir utilisé le système !");
				  System.exit(0);
			      break;
			      
			  default :
				  System.out.println("Erreur faites le bon choix");
			  
			  }
				  	  
		  }

	}

}