package td6.repository;
import java.util.*;
public class EtudiantRepositoryMemoire implements Repository<Etudiant,String> {
	private Map<String,Etudiant> data = new HashMap<>();

	public Etudiant findById(String id){
		if(id==null) throw new IllegalArgumentException("Error : Id null");
		return data.get(id);
	}

	public void save(Etudiant e){
		if(e==null) throw new IllegalArgumentException("Error : Enites null");
		if(e.id == null) throw new IllegalArgumentException("Error : Id null");
		else {
			data.put(e.id,e);
		}
	}


	public void deleteById(String id){
		if(id==null) throw new IllegalArgumentException("Error : Id null");
		data.remove(id);
	}
}