package td5.personnes;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
public class TestPersonnes {
	public static void main(String[] args) {

		Personne p1 = new Personne("imrane","anounou",18);
		Personne p2 = new Personne("hamid","farid",20);
		Personne p3 = new Personne("said","lambda",12);


		Etudiant s1 = new Etudiant("imrane","anounou",18,"GI");
		Etudiant s2 = new Etudiant("hamid","farid",20,"IDSD");
		Etudiant s3 = new Etudiant("said","lambda",12,"GE");


		Enseignant e1 = new Enseignant("imrane","anounou",18,"java");
		Enseignant e2 = new Enseignant("hamid","farid",20,"c++");
		Enseignant e3 = new Enseignant("said","lambda",12,"Data Structor");
		List<Personne> list = new ArrayList<>(Arrays.asList(p1, p2, p3, s1, s2, s3, e1, e2, e3));


		for(Personne  personne: list){
			personne.sePresenter();
		}

		// p1.sePresenter();
	}
}