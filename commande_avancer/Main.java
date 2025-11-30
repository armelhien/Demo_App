package commande_avancer;
import java.util.*;

public class Main {
    
	public static int lireEntier(Scanner sc) {
		while(!sc.hasNextInt()) {                        //tant que l'entrée n'est pas un entier
			System.out.println("Entrez un chiffre");
			sc.nextLine();                              //pour eviter la boucle infinie
		}
		int val = sc.nextInt();
		return val;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
    
		MenuPlat menu = new MenuPlat();                            //Creation d'un menu

		GestionCommande gestion = new GestionCommande();          //Creation d'un objet qui gère les commande
		
		System.out.println("=======BIENVENUE AU RESTAURANT========");
		
		int choix = -1;  // Initialisation à -1 pour démarrer la boucle
				
		do {
			System.out.println("\n1. Voir le menu");
			System.out.println("2. Passer une commande");
			System.out.println("3. Annuler une commande");
			System.out.println("4. Afficher toutes les commandes");
			System.out.println("5. Afficher le montant total");	
			System.out.println("6. Quitter");
			System.out.println("Votre choix :");
			
			choix = lireEntier(sc);              //On l'utilise pour securiser la methode
			sc.nextLine();                      //pour vider le buffer après nextInt()
			
			switch(choix) {
			case 1 :				
				menu.affichermenu();          //afficher le menu depuis MenuPlat
				break;
				
				
			case 2 :
				boolean continuerCommande = true;                          // Booléen de contrôle de sous-boucle
				
					while(continuerCommande) {
					System.out.println("Nom du plat à commander :");
					String plat = sc.nextLine().trim();
					gestion.ajouterCommande(plat);                     //la méthode vérifiera si le plat existe
					
					int sousChoix = -1;
                    while(true) {
                    	System.out.println("1. Continuer la commande");
    					System.out.println("2. Terminer la commande");
    					System.out.println("Votre choix :");
    					if(sc.hasNextInt()) {
    						sousChoix = lireEntier(sc);
    						sc.nextLine();  //nettoyer le buffer
    						if(sousChoix == 1 || sousChoix == 2) {
    							break;
    						}else {
    							System.out.println("Choix invalide taper 1 ou 2.");
    						}
    					}else {
    						System.out.println("Veuillez entrer un chiffre !");
    						sc.nextLine();
    					 }   					    					
    				  }		
					if(sousChoix ==2) {
						continuerCommande = false;            //on arrête la commande
						//enregistrer les commandes dans le fichier après la boucle
						gestion.enregistrerDansFichier();
                    }					
				}				
				break;
				
			case 3 :
				//Annuler une commande
				System.out.println("Nom du plat à annuler :");
				String platAnnule = sc.nextLine().trim();
				gestion.annulerCommande(platAnnule);                //supprimer de la liste
				gestion.enregistrerDansFichier();                  //mise à jour du fichier
				break;
				
			case 4 :
				//Afficher les commande enregistrées
				gestion.afficherCommande();
				break;
				
			case 5:
				//Calcul du total
				double total = gestion.calculerTotal();
				System.out.println("Total à payer : "+total+ "FCFA");
				break;
				
			case 6 :
				System.out.println("Au revoir !");
				break;
				
			default :
				System.out.println("Choix invalide !");
				break;
			 }
				
			}	while(choix != 6);	  //La boucle continue tant que le choix est différent de 6
		
			
		sc.close();        //fermeture de scanner
	}

}
