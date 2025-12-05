package td6.paiement;
public class PaiementCarteBancaire implements MoyenPaiement {
	private String numeroDeCompte;
	private int cvv;

	public PaiementCarteBancaire(String numeroDeCompte , int cvv){
		this.numeroDeCompte = numeroDeCompte;
		this.cvv = cvv;
	} 

	public void payer(double montant){
		System.out.println("Paiement effectuee <Methode> {Cart Bancaire}");
	}
}