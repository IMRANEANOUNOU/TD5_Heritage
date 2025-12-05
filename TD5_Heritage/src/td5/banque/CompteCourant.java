package td5.banque;
public  class CompteCourant extends Compte{
	public double decouvertAutorise;

	public CompteCourant(String numero,double solde,double decouvertAutorise){
		super(numero,solde);
		this.decouvertAutorise = decouvertAutorise;
	}

	public boolean retirer(double montant){
		double newSold = this.solde - montant;
		if(newSold < -this.decouvertAutorise){
			return false;
		}else{
			this.solde = newSold;
			return true;
		}
	}

	public  void appliquerInterets(){
		System.out.println("Pas d'interets dans ce type de compte <CompteCourant>");
	}

	public void imprimerInfos() {
		System.out.println("Compte Courant Infos : \nnumero => " + this.numero + "\nSolde => " + this.solde + "\ndecouvertAutorise => " + this.decouvertAutorise + "\n");
	}
}