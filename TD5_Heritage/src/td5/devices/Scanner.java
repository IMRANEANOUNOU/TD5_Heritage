package td5.devices;
public class Scanner extends Appareil{
	public int vitesse;

	public Scanner(String marque,int vitesse){
		super(marque);
		this.vitesse = vitesse;
	}


	public void allumer(){
		System.out.println("Scanner allumee !");
	}

	public void afficherInfos(){
		super.afficherInfos();
		System.out.println("Scanner vitesse : " + this.vitesse);
	}

}