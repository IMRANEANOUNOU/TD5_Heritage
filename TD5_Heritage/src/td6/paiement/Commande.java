package td6.paiement;
public class Commande {
	private MoyenPaiement moyenPaiement;

	public Commande(MoyenPaiement moy){
		this.moyenPaiement = moy;
	}

	public void valider(double montant){
		moyenPaiement.payer(montant);
	}
}