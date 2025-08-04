package Pack1;

public class Classe2 {
	/*
	public void afficherMessage() {
		
		System.out.println("bonjour");
	}
	
	public void methodeAvecParametre( String prenom ) {
	
		System.out.println("je suis " + prenom);
	}

	public int addition(int i, int a) {
		int resultat = i+a;
		return resultat;
		
	}
	
	public double prixTotal(double prixUnitaire , double quantite , double reduction) {
		
		double prixtotal = prixUnitaire * quantite ; 
		prixtotal -= prixtotal * (reduction/100);
		return prixtotal;
		}
	*/
	
	
	
	public void MoyenDesNotes (double[]notes) {
		
		double somme = 0;
		int n = notes.length;
		double moyenne =0 ;
		int moyenneSup =0;
		
	for(int i=0 ; i<n ; i++) {
		
		somme = notes[i];
		moyenne += somme / n;
		
	}
	
	for(int i =0; i<n ; i++) {

	if(notes[i] >= moyenne) {
		moyenneSup++;
			
	}
		
	}
	
	System.out.println("la moyenne des notes est " + moyenne );
	System.out.println("le nombre d'élèves ayant une note supérieure à la moyenne " + moyenneSup );
	}
	
	
	
	 
}
