package td6.tri;
import java.util.*;
public class TestTris {
	public static void main(String[] args) {
		Etudiant e1 = new Etudiant("imrane",19,20);
		Etudiant e2 = new Etudiant("said",14,17);
		Etudiant e3 = new Etudiant("zahira",16,33);

		List<Etudiant> l = new ArrayList<>(Arrays.asList(e2,e1,e3));
		System.out.println("Avans tri :");
		System.out.println(l);
		
		System.out.println("tri par Nom:");
		Collections.sort(l,new TriParNom());
		System.out.println(l);

		System.out.println("tri par Age:");
		Collections.sort(l,new TriParAge());
		System.out.println(l);

		System.out.println("tri par Moyenne:");
		Collections.sort(l,new TriParMoyenne());
		System.out.println(l);
	} 
}