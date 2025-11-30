package parking;
import java.util.Scanner;
public class GestionParking {
	
    public static int lireEntier(Scanner sc) {
    	while(!sc.hasNextInt()) {
    		System.out.println("Entrez un chiffre");
    		sc.next();          //ignore l'entrée invalide
    	}
    	int val = sc.nextInt();
    	sc.nextLine();
    	return val;
    }
	
    
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choix;
		
		while(true) {
			System.out.println("==========GESTION DE PARKING===========");
			System.out.println("1.Ajouter un vehicule");
			System.out.println("2.Afficher tous les vehicules");
			System.out.println("3.Rechercher un vehicule par son immatriculation");
			System.out.println("4.Modifier l'immatriculation");
			System.out.println("5.Trier les vehicules");
			System.out.println("6.Supprimer un vehicule");
			System.out.println("7.Quitter");
			System.out.print("Votre choix : ");
			
			choix = lireEntier(sc);
			
			
			switch(choix) {
			case 1 :
				//Ajouter unvehicule
				System.out.println("Immatriculation");
				String immatAjouter = sc.nextLine();
				System.out.println("Marque");
				String marqueAjouter = sc.nextLine();
				Vehicule.ajouterVehicule(immatAjouter, marqueAjouter);
				System.out.println("Vehicule ajouté !");
				break;
				
			case 2 : 
				//Liste de tous les vehicules
				Vehicule.afficherV();
				break;
			
			case 3 :
				//Rechercher un vehicule par son immatriculation
				System.out.println("Rechercher un vehicule par son immatriculation");
				String immatRecher = sc.nextLine();
				Vehicule v = Vehicule.rechercherVehi(immatRecher);
				if(v != null) {
					
					System.out.println("Vehicule trouvé !");
				}
				else {
					System.out.println("Vehicule non trouvé !");
				}
				break;
				
			case 4 :
				//Modifier l'immatriculation d'un vehicule
				System.out.println("Ancien immatriculation:");
				String immatAncien = sc.nextLine();		
				System.out.println("Nouvel immatriculation:");
				String immatNouvel = sc.nextLine();
				boolean modifie = Vehicule.modifierImmat(immatAncien, immatNouvel);
				if(modifie) {
					System.out.println("Immatricuation modifier avec succès !");
				}
				else {
					System.out.println("Erreur de modification");
				}
				break;
				
			case 5 :
				//trier les vehicules par immatriculation et par marque
				System.out.println("1.Trier par Immatriculation");
				System.out.println("2.Trier par Marque");
				int critere = lireEntier(sc);
				if(critere == 1) {
					if(Vehicule.trierParImmat()) {
						System.out.println("Liste des immatriculations");
						for(Vehicule ve : Vehicule.getVehicule()) {
							System.out.println("-"+ve.getImmat());
						}
					}
					else  {
						System.out.println("Aucun vehicule à trier !");
					   }
				    }
					else if(critere == 2) {
						if(Vehicule.trierParMarque()) {
							System.out.println("Liste des marque");
							for(Vehicule ve : Vehicule.getVehicule()) {
								System.out.println("-"+ve.getMarque());
							}
					 }
						else {
							System.out.println("Aucun vehicule à trier !");
						}						
					 }
					else {
							System.out.println("Coix invalide !");
					}
				break;
				
				
			case 6 :
				//Supprimer un vehicule
				System.out.println("Immatriculation du vehicule à supprimer");
				String immatSupp = sc.nextLine();
				boolean sup = Vehicule.supprimerVehicule(immatSupp);
				if(sup) {
					System.out.println("Vehicule supprimé avec succès !");
				}
				else {
					System.out.println("Vehicule non trouvé !");
				}
				break;
				
			case  7:
				//Quitter le programme
				System.out.println("Merci d'avoir visiter notre programme !");
				System.exit(0);
				break;
				
			default :
				System.out.println("erreur ! Entrez le bon chiffre");
		
			}
					
		}
				
	}

}
