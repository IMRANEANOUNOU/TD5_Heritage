package td6.tri;
import java.util.*;
public class TriParMoyenne implements Comparator<Etudiant>{
	@Override
	public int compare(Etudiant e1,Etudiant e2){
		return Double.compare(e1.moyenne,e2.moyenne);
	}
}
 