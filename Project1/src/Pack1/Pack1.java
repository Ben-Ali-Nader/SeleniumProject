package Pack1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Pack1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	//	Classe2 classe2 = new Classe2();
		
	//	double[] notes = {5,5};
	//	classe2.MoyenDesNotes(notes);
		
		
	//  Claase3 classe3 = new Claase3();
    //  double[] notes = {10.0, 15.2 , 14.2 , 15,0 , 12.9 };
    //  int analyseDesNotes = classe3.moyenneDesNotes(notes);
     
	//	Classe4 chat = new Classe4();
	//	chat.nom = "Minou";
	//	chat.age = 3;
	//	chat.faireDuBruit();
	
	//	CompteBancaire x = new CompteBancaire();
	//	double[] mantant = {12.2 , 15.4 , 124.1};
	//	x.deposer(mantant);
		
	/*Voiture	voiture = new Voiture();
	voiture.setMarque("golf");
	voiture.setAnnee(1900);
	System.out.println(voiture.getMarque());
	System.out.println(voiture.getAnnee());
	
	Voituresportif voiturespor = new Voituresportif();
	voiture.demarrer();
	*/
		//voiturespor.demarrer();
	
	//Animal monAnimal = new Chien();
	//monAnimal.parler();
	
/*	Employe employe = new EmployeTempsPlein("nader",3000,500);
	System.out.println(employe.calculerSalaire());
	
	employe= new EmployeTempsPartiel("nader",3000,60);
	 System.out.println(employe.calculerSalaire());
	*/
		
		
	/*	List<String> fruit = new ArrayList<String>();
		fruit.add("pomme");
		fruit.add("banane");
		fruit.add("orange");
		System.out.println("la liste des fruits est  : " + fruit);
		System.out.println("la premiere fuit est : " + fruit.get(0));
		fruit.remove(2);
		System.out.println("la liste des fruits est  : " + fruit);
		System.out.println("la taille de la liste est : " + fruit.size());
	*/	
		
	/*	List<Integer> arrayList = new ArrayList<Integer>();
	    int nbr = 1000;
		double debutA = System.currentTimeMillis();
		for(int i =0; i< nbr ; i++) {
			arrayList.add(0,i);
		}
		
		double finA = System.currentTimeMillis();
		double temps = finA - debutA ;
		System.out.println(temps);
		
		
		
		List<Integer> linkedList = new LinkedList<Integer>();
	    int nbr1 = 1000;
		double debutL = System.currentTimeMillis();
		for(int i =0; i< nbr1 ; i++) {
			linkedList.add(0,i);
		}
		
		double finL = System.currentTimeMillis();
		double temps1 = finL - debutL ;
		System.out.println(temps1);
		
		
		Set<String> set = new HashSet<String>();
		set.add("pomme");
		set.add("banane");
		set.add("orange");
		System.out.println("Hset : " + set);
		
		Set<String> set2 = new TreeSet();
		
		set2.add("pomme");
		set2.add("banane");
		set2.add("orange");
		System.out.println("Hset : " + set2);
		
		Map<Integer, String> hashmap = new HashMap<Integer, String>();
		hashmap.put(001, "nader");
		hashmap.put(002, "nesrine");
		hashmap.put(003, "ahlem");
		hashmap.put(003, "chiheb");
		System.out.println(hashmap);
		
		System.out.println(hashmap.get(002));
		System.out.println(hashmap.get("nesrine"));
		
		hashmap.remove(003);
		System.out.println(hashmap);
		
		*/
		
		
		int i =10;
		int a = 1;
		
		
		try {
			
		int resultat = i/a;
		System.out.println(resultat);
		
		} catch (ArithmeticException e) {
			System.out.println("erreur de devision");
		} finally {
			System.out.println("calcul terminer avec echec ");
		}
		

		
		
		
		
		
		
	
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
