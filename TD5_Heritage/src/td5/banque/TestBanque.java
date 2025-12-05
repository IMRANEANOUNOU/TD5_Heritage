package td5.banque;
public class TestBanque {
	public static void main(String[] args) {
		CompteCourant Cc1 = new CompteCourant("012839",10000,100);
		CompteCourant Cc2 = new CompteCourant("013435",6000,200);

		CompteEpargne Ce1 = new CompteEpargne("012839",10000,5);
		CompteEpargne Ce2 = new CompteEpargne("013435",6000,3);

		Cc1.deposer(100);
		Cc2.deposer(400);
		Ce1.deposer(100);
		Ce2.deposer(50);

		Cc1.retirer(10150);
		Cc2.retirer(6600);
		Ce1.retirer(500);
		Ce2.retirer(7000);

		System.out.println("=== Comptes Courant ===");
        System.out.println("CC1 solde: " + Cc1.solde);
        System.out.println("CC2 solde: " + Cc2.solde);

        System.out.println("=== Comptes Epargne ===");
        System.out.println("CE1 solde: " + Ce1.solde);
        System.out.println("CE2 solde: " + Ce2.solde);

        System.out.println("\nTest un CompteCourant :");
        System.out.println("Retirer 60 de Cc1 : " + Cc1.retirer(60));
        System.out.println("Retirer 50 de Cc1 : " + Cc1.retirer(50));

        System.out.println("\nTest CompteEpargne :");
		System.out.println("Retirer 500 de Ce1 : " + Ce1.retirer(500));
	System.out.println("Retirer 20000 de Ce1 : " + Ce1.retirer(20000)); 

	System.out.println("\nTest appliquerInterets :");
	Cc1.appliquerInterets();
	Ce1.appliquerInterets();


	System.out.println("\nTest imprimerInfos :");
	Cc1.imprimerInfos();
	Cc2.imprimerInfos();
	Ce1.imprimerInfos();
	Ce2.imprimerInfos();

	}
}