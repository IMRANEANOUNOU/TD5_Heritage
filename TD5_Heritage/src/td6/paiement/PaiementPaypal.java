package td6.paiement;
public class PaiementPaypal implements MoyenPaiement {
	private String email;
	private String token;

	public PaiementPaypal(String email , String token){
		this.email = email;
		this.token = token;
	} 

	public void payer(double montant){
		System.out.println("Paiement effectuee !<Methode> {Paypal}");
	}
}