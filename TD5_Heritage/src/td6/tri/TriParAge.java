package td6.tri;
import java.util.*;
public class TriParAge implements Comparator<Etudiant>{
	@Override
	public int compare(Etudiant e1,Etudiant e2){
		return Integer.compare(e1.age,e2.age);
	}
}
 