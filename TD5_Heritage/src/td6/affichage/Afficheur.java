package td6.affichage;
import java.util.*;
public class Afficheur{
	public static void main(String[] args) {
		Personne person = new Personne("imrane","anounou",18);
		Produit product = new Produit("Smart Tv",2000);
		Cours cours = new Cours("Java OOP",2.5);

		List<Affichable> list = new ArrayList<>(Arrays.asList(person,product,cours));

		for(Affichable a : list){
			a.afficher();
		}
	}
}