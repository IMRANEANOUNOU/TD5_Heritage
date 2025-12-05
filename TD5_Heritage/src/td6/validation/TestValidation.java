package td6.validation;

public class TestValidation {
	public static void main(String[] args) {
		ValidateurEmail v = new ValidateurEmail();

		
		System.out.println(v.estValide("said@uca.ac.ma"));
		System.out.println(v.estValide("imrane77"));
		System.out.println(v.estValide("fahd@gmail.com"));

	}
}