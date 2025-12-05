package td6.affichage;
public class Personne implements Affichable {
	private String nom;
	private String prenom;
	private int age;

	public Personne(String nom,String prenom,int age){
		this.nom = nom;
		this.prenom = prenom;
		this.age = age;
	}
	public void afficher(){
		System.out.println("\nPersonne Infos :");
		System.out.print("Nom : " + this.nom);
		System.out.print("\tPrenom : " + this.prenom);
		System.out.println("\tAge : " + this.age);
	}
}