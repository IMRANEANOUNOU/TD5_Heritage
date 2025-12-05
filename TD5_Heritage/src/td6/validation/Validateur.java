package td6.validation;

// @FuncionnalInterface
public interface Validateur<T> {
	boolean estValide(T valeur);
}