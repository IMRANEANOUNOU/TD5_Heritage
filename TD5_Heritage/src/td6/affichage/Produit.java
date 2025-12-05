package td6.affichage;
public class Produit implements Affichable {
	private String nom;
	private double prix;
	

	public Produit(String nom,double prix){
		this.nom = nom;
		this.prix = prix;
	}

	public void afficher(){
		System.out.println("\nProduit Infos :");
		System.out.print("Nom : " + this.nom);
		System.out.println("\tPrix : " + this.prix + "$");
	}
}