package td5.formes;
public class Rectangle extends Forme{
	public double largeur;
	public double hauteur;

	public Rectangle (double largeur,double hauteur){
		this.largeur = largeur;
		this.hauteur = hauteur;
	}

	public double aire(){
		return largeur*hauteur;
	}

	public double perimetre(){
		return 2*(largeur+hauteur);
	}
}