package td6.paiement;
public class TestPaiement{
	public static void main(String[] args) {
		Commande c1 = new Commande(new PaiementPaypal("imrane@gmail.com","112HHJD33jo2i"));
		Commande c2 = new Commande(new PaiementCarteBancaire("22039",359));
		Commande c3 = new Commande(new PaiementCompteInterne("IJ123",10029));


		c1.valider(1000);
		c2.valider(2333.5);
		c3.valider(500.10);
	}
}