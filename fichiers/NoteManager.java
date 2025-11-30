package fichiers;
import java.io.FileWriter;        //pour écrire dans un fichier
import java.io.IOException;       //pour gerer les erreurs
import java.util.ArrayList;       //pour stocker les notes dans une liste
import java.util.List;
import java.util.Scanner;         //pour les saisis des urilisateurs


public class NoteManager {

	public static double lireEntier(Scanner sc)  {
		//verifier que l'entrer est un nombre réel
		while(!sc.hasNextDouble()) {
			System.out.println("Entrée un chiffres !");
			sc.next();				
		}
           double val = sc.nextDouble();
           return val;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Double> notes = new ArrayList<>();          //Liste pour stocker les notes
		double note;                                     //variable pour stocker temporairement les notes
        
		System.out.println("======SAISIE DE NOTES=======");
		
		while(true) {
			System.out.println("Entrez une note (ou -1 pour arrêter) :");
						
			note = lireEntier(sc);       //saisie au clavier
			if(note == -1) break;        //condition d'arrêt
				
			if(note >=0 && note <=20) {
				notes.add(note);        //ajouter note
			}
			else {
				System.out.println("La note doit être entre 0 et 20 !");
			}
		}
		
		//affichage de toutes les notes
		System.out.println("\n Notes saisies :");
		for(double n : notes) {              //parcourir la liste des notes
			System.out.println("_"+n);
		}
		
		//calcul la moyenne
		double somme = 0;
		for(double n : notes) {
			somme+=n;
		}
		
		double moyenne = notes.isEmpty() ? 0 : somme / notes.size();
		System.out.println("Moyenne :"+moyenne);
		
		//Ecriture des notes dans un fichier text
		try {
			FileWriter writer = new FileWriter("notes.txt");      //gestion du fichier 
			for(double n : notes) {
				writer.write(n + "\n");                   //ecire chaque note sur une ligne
			}
			writer.write("Moyenne :"+moyenne);           //ecire la moyenne à la fin
			writer.close();                             //fermeture du fichier
			System.out.println("Note enregistrées dans botes.txt !");
		}
		catch(IOException e) {
			System.out.println("Erreur lors de l'écriture du fichier !");
			e.printStackTrace();   //afficher l'erreur
		}
		
		sc.close();	
		
	}

}
