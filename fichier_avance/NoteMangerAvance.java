package fichier_avance;
import java.io.*;           //importation des classes pour gerer les fichiers
import java.util.*;

public class NoteMangerAvance {

	public static double lireDouble(Scanner sc) {
		while(! sc.hasNextDouble()) {                        //tant que l'utlisateur n'entre pas un nombre réel
			System.out.println("Entrez un chiffre !");      //afficher une erreur
			sc.next();                                     //ignore les mauvais saisie
		}
		double val = sc.nextDouble();                    //lecture du nombre saisi
		                               //lecture du prochain (pour éviter bug si deux chiffres)
		return val;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Double> notes = new ArrayList<>();      //liste pour stocker les notes
		
		File fichier = new File("notes.txt");        //fichier contenant les notes
		
		//lecture du fichier s'il existe
		if(fichier.exists()) {
			System.out.println("Lecture des notes existantes :");
			
			//buffereadReader(...) enveloppe le fileReader pour ajouter la fonctionnalité de lecture ligne par ligne
			//FileReader(fichier) est une classe qui permet de lire un fichier caractère par caractère
			try (BufferedReader reader = new BufferedReader(new FileReader(fichier))) {
				String ligne;                                 //chaine pour lire chaque ligne du fichier
				while((ligne = reader.readLine()) != null) { //parcour ligne par ligne
					try {
						//Ignore la ligne des moyenne
						if(ligne.startsWith("Moyenne")) continue; 
						double n = Double.parseDouble(ligne); //convertir la ligne en double
						notes.add(n);                        //ajouter la note à la liste
						System.out.println("."+n);
					} catch(NumberFormatException e) {
						//ignore les ligne non numérique
					}
				}				
			}catch(IOException ex) {     //en cas d'erreur d'accès au fichier
				System.out.println("Erreur lors de la lecture !");
				ex.printStackTrace();    //afficher les détails de l'erreur
			}			
		}else {                        //si le ficher n'existe pas encore
			System.out.println("Aucun fichier existant."); 
		}
		
		//ajouter de nouvelle notes
		System.out.println("\n===== AJOUT DE NOUVELLES NOTES =====");
	
		while(true) {  //début d'une bouvle infinie pour permettre l'ajout de plusieurs notes
			System.out.println("Entrez une note(-1 pour arrêtez, -2 pour réinitialiser le fichier) :");
		
		   double note = lireDouble(sc);     //lit la note saisie par l'utilisateur
		
		   if(note == -1) break;            //si il entre untre -1, on sort de la boucle
		   
		   if(note == -2) {                //réinitialiser le fichier si il entre -2
			
			try (FileWriter fw = new FileWriter(fichier)) {
				fw.write(" ");  //vide le fichier
				notes.clear();  //vide la liste
				System.out.println("Fichier vidé !");
			}catch(IOException e) {           //en cas d'erreur d'écriture, on afficheun message d'erreur
				System.out.println("Impossible de vider le fichier !");
			  }
				continue;		//reprend la boucle depuis le début on ne traite pas -2 comme une note
		    }
			
		   if(note>= 0 && note<=20) {
			   notes.add(note);
		    }else {
			    System.out.println("Note invalide (0 à 20) !");
		    }
		}	
	 
	     
	    //verifier si il y a des notes à afficher
	    if(notes.isEmpty()) {
	    	System.out.println("Aucune note !");
	    }else {
	    	double somme = 0;              //somme des notes
	    	double min = 20;              //Minimum initialisé au maximum possible
	    	double max = 0;               //MAximum initialisé au minimum possible
	    	
	    	 for(double n : notes) {      //parcourir la liste
	 	    	somme += n;               //ajoute la note à la somme totale
	 	    	if(n < min) min = n;      //met à jour la note minimale si nécessaire
	 	    	if(n > max) max = n;      //met à jour la note maximale si nécessaire
	 	    }
	
	    double moyenne = somme / notes.size();    //calcule la moyenne
	    //afficher les statistique calculées
	    System.out.println("-Moyenne :"+moyenne);
	    System.out.println("-Note min :"+min);
	    System.out.println("-Note max :"+max);
	    
	    //ecriture dans le fichier
	    try(PrintWriter writer = new PrintWriter(new FileWriter(fichier))) {
	    	for(double n : notes) {
	    		writer.println(n);   //écrire chaque note sur une ligne
	    	}
	    	writer.println("Moyenne :"+moyenne);    //ajout de la moyenne
	    	System.out.println("Notes enregistrées !");
	    }catch(IOException ex) {
	    	System.out.println("Erreur d'écriture !");
	    	ex.printStackTrace();      //afficher les details de l'erreur
	    }
	}

	    sc.close();
	}   
}