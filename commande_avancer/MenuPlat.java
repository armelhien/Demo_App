	
package commande_avancer;
import java.util.HashMap;                   // Importation de la classe HashMap (table de hachage)
import java.util.Map;                      // Importation de l’interface Map, utilisée pour les dictionnaires (clé/valeur)


public class MenuPlat {
     //Dictionnaire(clé = nom du plat, valeur = prix)
	private static final Map<String, Double> menu = new HashMap<>();
	
	static {                       // Bloc d'initialisation statique : exécuté une seule fois quand la classe est chargée
		//Plat et prix prédéfinie
		menu.put("Pizza", 5000.0);
		menu.put("Burger", 2000.0);
		menu.put("Frites", 1000.0);
		menu.put("Salade", 2500.0);
		menu.put("Poulet", 4000.0);
		menu.put("Boisson", 2000.0);
		menu.put("Poisson braiser", 3500.0);
	}
	
	//Methode pour obtenir le prix d'un plat insensible à la casse
	public static Double getPrix(String nomPlat) {                        
		for(Map.Entry<String, Double> entry : menu.entrySet()) {                 // Parcours de chaque entrée (clé/valeur) dans le menu
			if(entry.getKey().equalsIgnoreCase(nomPlat)) {                      //Comparaison insensible à la case
				return entry.getValue();                                       //retourne le prix du plat
			}
		}  
		return 0.0;
	}
	
	//methode pour verifier si un plat existe dans le menu
	public static boolean platExiste(String nomPlat) {
		for(String plat : menu.keySet()) {                             //Parcours de toutes les clés du dictionnaire (noms de plats)
			if(plat.equalsIgnoreCase(nomPlat)) {                      //si un palt correspond (casse ignorée)
				return true;                                         //le plat existe
			}			
		}
		return false;
	}
	
	//Afficher le menu
	public static void affichermenu() {
		System.out.println("\n==========MENU=========");                                  //Titre du menu
		for(Map.Entry<String, Double> entree : menu.entrySet()) {                        //Parcours de chaque entrée dans le menu
			System.out.println(entree.getKey()+ "-" +entree.getValue()+ "F");           //Affiche le nom du plat et son prix
		}
		System.out.println("====================");
	}
	
}
