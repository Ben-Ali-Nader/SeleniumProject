package Pack1;

public class CompteBancaire {
	double solde ;
	
	public void deposer (double mantant[]) {
		
		
		int n = mantant.length;
		
		for (int i=0; i<n ;i++){
			
			if (mantant[i]>0) {
				
				solde +=mantant[i];
			}	
			}
		System.out.println(solde);
		}
	
	
        public double getsolde(){
		
		return solde;
		
		}
		
		}
	
		

	
	
	

