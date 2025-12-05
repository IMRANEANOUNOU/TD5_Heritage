package td5.devices;
public class Imprimante extends Appareil{
	public int resolution;

	public Imprimante(String marque,int resolution){
		super(marque);
		this.resolution = resolution;
	}


	public void allumer(){
		System.out.println("Imprimante allumee !");
	}

	public void afficherInfos(){
		super.afficherInfos();
		System.out.println("Impremente resolution : " + this.resolution);
	}

}