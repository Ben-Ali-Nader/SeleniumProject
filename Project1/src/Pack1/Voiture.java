package Pack1;

public class Voiture {
	
	private String marque;
	private int annee;
	
	public String getMarque() {
		return marque;
	}
	public void setMarque(String marque) {
		this.marque = marque;
	}
	public int getAnnee() {
		return annee;
	}
	public void setAnnee(int annee) {
		
		if(annee>=2000) {
		this.annee = annee;
	}}
	 public void demarrer() {
		 System.out.println("la voiture est demarer  c");
	 }
	

}
