package Pack1;

public class EmployeTempsPlein extends Employe {
	
	private double prime;

	public EmployeTempsPlein(String nom, double salaireBase , double prime) {
		
		super(nom, salaireBase);
		this.prime=prime;
		
		
	}

	@Override
	public double calculerSalaire() {
		
		return salaireBase+prime;
		
	}
	
	
	
	
}
