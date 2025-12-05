package td6.affichage;
public class Cours implements Affichable {
	private String titre;
	private double volumeHoraire;
	

	public Cours(String titre,double volumeHoraire){
		this.titre = titre;
		this.volumeHoraire =volumeHoraire;
	}

	public void afficher(){
		System.out.println("\nCours Infos :");
		System.out.print("Titre : " + this.titre);
		System.out.println("\tVolume Horaire : " + this.volumeHoraire);
	}
}