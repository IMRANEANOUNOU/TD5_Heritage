package td5.banque;
public abstract class Compte {
	protected String numero;
	protected double solde;


	public Compte (String numero , double solde){
		this.numero = numero;
		this.solde = solde;
	}

	public void deposer(double montant){
		if(montant>=0)this.solde += montant;
		else throw new IllegalArgumentException("Le montant doit etre superieur a 0$");
	}
	public abstract boolean retirer(double montant);
	public void afficherSolde(){
		System.out.println("Votre solde  :  " + this.solde + " $");
	}

	public abstract void appliquerInterets();
	public abstract void imprimerInfos();
}