

package td6.paiement;
public class PaiementCompteInterne implements MoyenPaiement {
	private String compteId;
	private double solde;

	public PaiementCompteInterne(String compteId , double solde){
		this.compteId = compteId;
		this.solde = solde;
	} 

	public void payer(double montant){
		System.out.println("Paiement effectuee !<Methode> {Compte interne}");
	}
}