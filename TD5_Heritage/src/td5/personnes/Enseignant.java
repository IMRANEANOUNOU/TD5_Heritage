package td5.personnes;
public class Enseignant extends Personne{
	private String specialite;
	public Enseignant(String nom,String prenom,int age,String specialite){
		super(nom,prenom,age);
		this.specialite = specialite;
	}
	public void sePresenter(){
		System.out.println("Je m'appelle" + this.nom + this.prenom + ", j'ai "+ this.age + " de Specialite " + this.specialite);
	}
}