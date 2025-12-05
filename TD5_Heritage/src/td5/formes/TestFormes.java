package td5.formes;
import java.util.*;
public class TestFormes {
	public static void main(String[] args) {

	
		Cercle S = new Cercle(2);
		Rectangle R = new Rectangle(2,3);
		Carre C = new Carre(3);

		Forme[] formes =  {S,R,C};

		
		for(Forme f : formes){
			if(f instanceof Carre)System.out.println("\nCarre info :");
			else if(f instanceof Rectangle)System.out.println("\nRectangle info :");
			else if(f instanceof Cercle)System.out.println("\nCercle info :");
			System.out.println("aire : " + f.aire());
			System.out.println("perimetre : " + f.perimetre());
		} 
	}
}




//Q1) Pourquoi Carre peut-il hériter de Rectangle plutôt que directement de Forme ?
// car Carre est un cas exeptionnel d'un rectangle , donc c'est comme un rectangle de Largeure = hauteur ;

// Q2) Que se passe-t-il si vous faites Forme f = new Forme(); ? Devrait-on autoriser l’instan-
// ciation directe de Forme ?
// Le code march bien, C'est autoriser de instancier f 


// Q3) Transformer Forme en classe abstraite avec abstract double aire(); et abstract double
// perimetre();. Qu’est-ce que cela change ?
 
 //1 - On ne peux pas instancier un object de type Forme 
//2 - obligation de redefinire les methode abstrait aire et perimetre dans les sous classe , et sans corp dans la class Form