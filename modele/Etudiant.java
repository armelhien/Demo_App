package com.mabase.modele;
import java.util.ArrayList;
import java.util.List;

public class Etudiant {
    private String nom;
    private int age;
    
    //liste static partagée entre tous les objets pour stocker les étudiants
    private static ArrayList<Etudiant> etudiant = new ArrayList<>();
    
    public Etudiant(String nom, int age) {
    	this.nom = nom;
    	this.age = age;
    }
	//setter pour modifier le nom
    public void setNom(String nom) {
    	this.nom = nom;
    }
    //setter pour modifier l'age
    public void setAge(int age) {
    	this.age = age;
    }
    //getter pour récupérer le nom
	public String getNom() {
		return nom;
	}
	//getter pour récupérer l'age
	public int getAge() {
		return age;
	}
	
	
	//methode d'affichage des informations d'un étudiant
	public void afficher() {
		System.out.println("Nom :"+nom+ ", Âge :"+age);
	}
	
	
	//methode static pour ajouter un étudiant dans la liste
	 public static void ajouterEtudiant(String nom, int age) {
	    	Etudiant e = new Etudiant(nom, age);             // créer un nouvel étudiant
	    	etudiant.add(e);                                //ajouter un étudiant
	    }
	 
	 
	    
	    public static void afficherInfos() {
	    	for(Etudiant e : etudiant) {            //parcours la liste
	    		e.afficher();                      //affiche chaque étudiant
	    	}
	    }	
	    	
	    	
	    //méthode static pour réchercher un étudiant par son nom
	    	public static Etudiant rechercherEtudiant(String nomRechercher) {
	    	for(Etudiant e : etudiant) {  //parcours la liste
	    		if(e.getNom().equalsIgnoreCase(nomRechercher)) {               //compare les nom sans tenir compte de la casse
	    		    return e;                     //retourne l'étudiant trouvé
	    			}
	    		}
	    		return null;                    //aucun étudiant trouvé
	    	}
	    	
	    	
	    	
	    	//methode static pour modifier l'age d'un érudiant existant
	    	public static boolean modifierAge(String nom, int age) {
	    		Etudiant e = rechercherEtudiant(nom);            //rechercher l'étudiant
	    		if(e != null) {                 //s'il existe
	    			e.setAge(age);          //met à jour son age
	    			return true;             //modification réussi
	    		}
	    		return false; //echec
	    	}
	    	
	    	
	    	
	    	//methode static pour supprimer un étudiant par son nom
	    	public static boolean supprimerEtudiant(String nom) {
	    		Etudiant e = rechercherEtudiant(nom);              //rechercher l'etudiant
	    		if(e != null) {                                  //s'il existe
	    			 etudiant.remove(e);                        //supprimer l'étudiant
	    			 return true;
	    		}
	    		return false;                           //echec de la suppression
	    	} 
	    		
	    }

