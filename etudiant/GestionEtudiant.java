package etudiant;
import java.util.Scanner;

public class GestionEtudiant {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choix; 
		while(true) {
			//affichage du menu
			System.out.println("\n======= GESTION DES ETUDIANTS =====");
			System.out.println("1. Ajouter un étudiant");
			System.out.println("2. Afficher tous les étudiants");
			System.out.println("3. Réchercher un étudiant");
			System.out.println("4. Modifier l'âge d'un étudiant");
			System.out.println("5. Supprimer un étudiant");
			System.out.println("6.Quitter");
			System.out.print("Votre choix :");
			
			
			choix = sc.nextInt();
			sc.nextLine();       // → ⚠️ Consommation du \n laissé par nextInt()
		
			
			//traitement du choix
			switch(choix) {
			
			case 1 :
				//ajouter étudiant
				System.out.println("Nom :");
				String nomAjout = sc.nextLine();          //lecture du nom
				System.out.println("Age :");             
				int ageAjout = sc.nextInt();               //lecture de l'âge
				Etudiant.ajouterEtudiant(nomAjout, ageAjout);     //appel de la methode d'ajout
				System.out.println("Etudiant ajouté !");  
				break;
				
			
			case 2 : 
				//afficher tous les étudiants
				System.out.println("Liste des étudiants ");  
				Etudiant.afficherTous();            //appel de la methode d'affichage
				break;
				
				
			case 3 :
				//Rechercher un étudiant
				System.out.println("Nom à rechercher :");  
				String rechercherNom = sc.nextLine();                          //lecture du nom
				Etudiant e = Etudiant.rechercherEtudiant(rechercherNom);        //appel de la methode rechercher un étudiant
				if(e != null) {                                   //s'il existe
					System.out.println("Etudiant trouvé !");
					e.afficher();
					
				}else {
					System.out.println("Etudiant non trouvé !");  

				}
				break;
				
				
			case 4 :
				//modifier l'age d'un etudiant
				System.out.println("Nom de l'étudiant à modifier l'âge !");
				String nomModif = sc.nextLine();                      
				System.out.println("Nouvel âge :");
				int nouvelAge = sc.nextInt();                      //lecture du nouvel âge
				sc.nextLine();
				boolean modifie = Etudiant.modifierAge(nomModif, nouvelAge);           //appel de la méthode de modification
				if(modifie) {
					System.out.println("Age modifier avec succès !");
				}
				else {
					System.out.println("Etudiant non trouvé !");
				}
				break;
				
				
			case 5 :
				//supprimer un étudiant
				System.out.println("Nom de l'étudiant à supprimer !");
				String nomSupp = sc.nextLine();
				boolean supprimer = Etudiant.supprimerEtudiant(nomSupp);                    //appel de la méthode supprimer
				if(supprimer) {
					System.out.println("Etudianst supprimé !");
				}
				else {
					System.out.println("Etudiant non trouvé !");
				}
				break;
				
				
			case 6 :
				//quitter le programme
				System.out.println("Merci d'avoir utilisé le système !");
				System.exit(0);     //fin du programme
				break;
				
				default :
					System.out.println("Choix invalide. Veuillez réessayer");
			
			}
			
		}


	}

}
