package td5.devices;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class TestAppareils {
	public static void main(String[] args) {
		Imprimante i1 = new Imprimante("Imp123",100);
		Imprimante i2 = new Imprimante("Imp456",140);
		Scanner s1 = new Scanner("Scanner123",1000); 
		Scanner s2 = new Scanner("Scanner786",1500);

		List<Appareil> list = new ArrayList<>(Arrays.asList(i1,i2,s1,s2)); 

		for(Appareil app : list){
			app.allumer();
			app.afficherInfos();
			System.out.println("_____________________________\n");
		}
	}
}