package Pack1;

public class Claase3 {

	public int moyenneDesNotes (double[] notes) {
		
		double somme =0;
		int n = notes.length;
		
		for ( int i =0; i< n;i++) {
			
			somme += notes[i];
			
		}
		
		double moyenne = somme / n;
		
		int moyenneSup =0;
		
		for (int i=0; i<n;i++) {
			
			if (notes[i]>moyenne) {
				moyenneSup++;
				
			}
		}
		
		System.out.println("la moyenne des notes est "+ moyenne);
		System.out.println("le nombre d'élèves ayant une note supérieure à la moyenne est "+ moyenneSup);
		
		
	
		return moyenneSup;
		
	}
	
	
	
	
	
	
	
}
