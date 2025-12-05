package td5.devices;
public abstract class Appareil {
	protected String marque;

	public Appareil(String marque){
		this.marque = marque;
	}

	abstract public void allumer();

	public void afficherInfos(){
		System.out.println("Marque de L'Appareil: " + this.marque);
	}
}