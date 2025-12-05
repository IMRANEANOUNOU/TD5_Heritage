package td5.banque;
public  class CompteEpargne extends Compte{
	public double tauxInteret;

	public CompteEpargne(String numero,double solde,double tauxInteret){
		super(numero,solde);
		this.tauxInteret = tauxInteret;
	}

	public boolean retirer(double montant){
		double newSold = this.solde - montant;
		if(newSold < 0){
			return false;
		}else{
			this.solde = newSold;
			return true;
		}
	}

	public  void appliquerInterets(){
		System.out.println("Interet appliquee avec success !");
		this.solde += this.solde*this.tauxInteret/100;
	}

	public void imprimerInfos() {
		System.out.println("Compte Courant Infos : \nnumero => " + this.numero + "\nSolde => " + this.solde + "\ntauxInteret => " + this.tauxInteret + "\n");
	}
}