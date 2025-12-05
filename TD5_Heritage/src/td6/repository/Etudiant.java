package td6.repository;

public class Etudiant {
    public String id;
    public String nom;
    public double moyenne;
    public int age;

    public Etudiant(String id, String nom, double moyenne, int age) {
        this.id = id;
        this.nom = nom;
        this.moyenne = moyenne;
        this.age = age;
    }

    
    public String toString() {
        return "Etudiant{" +
                "id='" + id + '\'' +
                ", nom='" + nom + '\'' +
                ", moyenne=" + moyenne +
                ", age=" + age +
                '}';
    }
}
