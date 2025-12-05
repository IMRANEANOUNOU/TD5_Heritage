package td5.formes;
import java.util.*;
public class Cercle extends Forme{
	private double rayon;


	public Cercle (double rayon){
		this.rayon = rayon;
	}

	public double aire(){
		return Math.PI*Math.pow(this.rayon,2);
	}

	public double perimetre(){
		return 2*Math.PI*this.rayon;
	}
}