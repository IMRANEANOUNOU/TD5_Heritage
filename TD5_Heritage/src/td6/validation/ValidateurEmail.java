package td6.validation;
import java.util.*;
public class ValidateurEmail implements Validateur<String> {

	public boolean estValide(String email){
		if(email == null) return false;
		boolean isvalide = email.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$");
		return isvalide;
	}
}