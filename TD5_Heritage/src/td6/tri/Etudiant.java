package td6.tri;

public class Etudiant {
	public String nom;
	public double moyenne;
	public int age;

	public Etudiant (String nom,double moyenne ,int age){
		this.nom = nom;
		this.moyenne = moyenne;
		this.age = age;
	} 

	public String toString(){
		return "Student's name => " + this.nom + "\nMoyenne => " + this.moyenne + "\nage => " + this.age + "\n";
	}	
}