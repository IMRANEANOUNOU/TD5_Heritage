package td5.personnes;
import java.util.*;
public class Etudiant extends Personne {
	private String filiere;

	public Etudiant(String nom,String prenom ,int age ,String filiere){
		super(nom,prenom,age);
		this.filiere = filiere;
	}

	public void sePresenter(){
		System.out.println("Je m'appelle" + this.nom + this.prenom + ", j'ai "+ this.age + " je suit un etudiant en " + this.filiere);
	}

}