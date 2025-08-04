package Pack1;

public class EmployeTempsPartiel extends Employe{
	
	
    int heuresTravaillees ;
	public EmployeTempsPartiel(String nom, double salaireBase , int heuresTravaillees ) {
		super(nom, salaireBase);
		this.heuresTravaillees = heuresTravaillees;
	}
	@Override
	public double calculerSalaire() {
		
		double cout = salaireBase/160;
		
		return cout*heuresTravaillees;
	}
	

}
