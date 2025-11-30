package commandes;
import java.io.*;
import java.util.*;

public class Gestion_commande {

	 static Scanner sc = new Scanner(System.in);
	
	
	public static String lireLine(Scanner sc) {
		while(!sc.hasNextLine()) {
			System.out.println("Erreur !");
			sc.next();
		}	 
		return sc.nextLine();
	}
	
	
		
	public static void main(String[] args) {
		
 		List<Commande> commande = new ArrayList<>();		 //liste des commandes
		File fichier = new File("commande.txt");            //fichier sauvegarder

		//=======Lecture des anciens commandes=======
		
		if(fichier.exists()) {
			System.out.println("Lecture des commandes existantes :");
			
		try(BufferedReader reader = new BufferedReader(new FileReader(fichier))){
			String ligne;
			while((ligne = reader.readLine()) != null ) {
				try {
					if(ligne.startsWith("Prix")) continue; 
					String[] parties = ligne.split(",");               //supposser que les données sont separées par des virgules
					String nomPlats = parties[0];                     //ex : "boisson"
					double Prix = Double.parseDouble(parties[1]);    //ex : "1111"
					Commande c = new Commande(nomPlats, Prix);      //crée un objet commande					
					commande.add(c);                               //on l'ajoute dans la liste
					System.out.println("Commande lue :"+c);
				}catch(NumberFormatException e) {
					System.out.println("Ligne ignorée :"+ligne);
				}
			}
		}catch(IOException ex) {
			System.out.println("Erreur lors de la lecture !");
			ex.printStackTrace();
		}
			
	}else {
		System.out.println("Aucun fichier existant.");
	}
		
		//======Ajout de nouvelles commandes=========
		
		System.out.println("=========AJOUT DE NOUVELLES COMMANDES========");
		
		while(true) {
			System.out.println("Entrez une commande(nom plat, prix) ou 'q' pour quitter, 'r' pour réinitialiser le fichier :");
			String input = lireLine(sc).trim();
			
		if(input.equalsIgnoreCase("q")) break;
		
		if(input.equalsIgnoreCase("r")) {
			try(FileWriter fw = new FileWriter(fichier)) {
				fw.write("");            //vider le fichier
				commande.clear();        //on vide la liste
				System.out.println("Fichier rénitialiseé !");
			
			}catch(IOException e) {
				System.out.println("Impossible de vider le fichier !");
			}
			continue;
		  }
		}
		//======Ajouter une nouvelle commande=======
		
		try {
			String input = sc.nextLine();
			String[] parties = input.split(",");
			String nomPlat = parties[0].trim();
			double prix = Double.parseDouble(parties[1].trim());
			Commande nouvelleCommande = new Commande(nomPlat, prix);
			commande.add(nouvelleCommande);
			System.out.println("Commande ajoutée :"+nouvelleCommande);
			
		}catch(Exception e) {
			System.out.println("Commande invalide !");
		}
		
		//========Sauvegarde les données=========
		
		try(PrintWriter writer = new PrintWriter(new FileWriter(fichier))) {
			for(Commande c : commande) {
				writer.println(c.getNomPlat() + "," + c.getPrix());
			}
			
			System.out.println("Commande enregistrée avec succès !");
		}catch(IOException exc) {
			System.out.println("Erreur d'écriture !");
			exc.printStackTrace();
		}
		
		sc.close();		
	}

}
