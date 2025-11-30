package commande_avancer; 
import java.util.*;                 // Importation de toutes les classes utilitaires Java (ArrayList, Iterator, etc.)
import java.io.*;                   // Importation des classes pour la gestion des fichiers
import java.text.SimpleDateFormat; // Importation de la classe pour formater la date et l'heure


public class GestionCommande {
		
      private static List<Commande> commande = new ArrayList<>();       // Liste statique pour stocker toutes les commandes
            
	public void ajouterCommande(String nomPlat) {		             //Ajouter une commande			
		if(MenuPlat.platExiste(nomPlat)) {                          //Verifie si le plat est dans le menu	
			double prix = MenuPlat.getPrix(nomPlat);               //recupère le prix du plat
			Commande cmd = new Commande(nomPlat, prix);           //Crée une nouvelle commande
			commande.add(cmd);			                         //ajouté la commande à la liste
			System.out.println("Commande ajoutée :"+cmd);			
		 }else {
			  System.out.println("Ce plat n'existe pas dans le menu !");
		     }	
	   }
	
	    
	  public void annulerCommande(String nomPlat) {		                    //Annuler une commande en donnant le nom du plat
		 
		  Iterator<Commande> it = commande.iterator();                     //Création d'un itération pour parcourir et modifier la liste
		  boolean trouve = false;                                         //Variable pour savoir si on a trouvé la commande à annuler
		  while(it.hasNext()) {                                          //Parcours toutes les commandes
			  Commande cmd = it.next();			                        //Recupère la commande actuelle
			  if(cmd.getNomPlat().equalsIgnoreCase(nomPlat)) {         //Si le plat correspond à celui à annuler
				  it.remove();                                        //supprimer la commande de la liste
				  System.out.println("Commande annulée :"+cmd);      //Afficher  un message de confirmation				 
				  trouve = true;                                   //marque que la commande a été trouvé
				  break;                                          //on supprime une seule commande du même nom (si doublon)
			  }			  
		  }
		  
		  if(!trouve) {                                        //Si aucune commande correspondante n'a été trouvé
			  System.out.println("Aucune commande trouvée pour ce plat.");
		  }			  
	  }
		  
	  
	  
	  public void afficherCommande() {                          //afficher toutes les commandes
		  if(commande.isEmpty()) {                             //Si la liste des commandes est vide
			  System.out.println("Aucune commande pour le moment.");
			  return;                                        //sort de la methode
		  }
		  System.out.println("Liste des commandes :");
		  for(Commande c : commande) {                     //Parcours la liste des commandes
			  System.out.println("- "+c);                 //Affiche chaque commande
		  }
	  }
	
	   
	  public static double calculerTotal() {                    //Methode pour calculer le prix total des commandes
		  double total = 0;                                    //iitialisation du total
		  
		  for(Commande cmd : commande) {                     //additionner le prix de chaque commande
			  total += cmd.getPrix();                       //ajout le prix du total
		  }
		  return total;                                   //retourne le montant total
	  }
	  
	  //Méthode pour enregistrer les commandes dans un fichier
	  public static void enregistrerDansFichier() {
		  try(BufferedWriter writer = new BufferedWriter(new FileWriter("Commande.txt"))){             //ouverture du fichier avec bufferedWriter
			  SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");                     //Formatage de la date et l'heure
			  writer.write("Liste des commandes enregistrées le "+sdf.format(new Date())+ "\n");     //Ecrit la date en tête du fichier
			  for(Commande cmd : commande) {                                                        //parcour de chaque commande
				  writer.write("- "+cmd.toString()+ "\n");				                           //ecrit la commande dans le fichier  
			  }
			  writer.write("Total à payer :"+calculerTotal()+ "F CFA\n");                         //ecrit le total des commandes
			  writer.flush();                                                                    //vide le tampon de sortie
			  System.out.println("Commandes enregistrées dans le fichier commande.txt.");       //message de confirmation à l'utilisateur
		  }catch(IOException e) {
			  System.out.println("Erreur d'enregistrement dans le fichier :"+e.getMessage());
		  }
	  }
}
