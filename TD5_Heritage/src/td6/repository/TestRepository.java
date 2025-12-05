package td6.repository;

import java.util.*;
public class TestRepository {
    public static void main(String[] args) {
        EtudiantRepositoryMemoire repo = new EtudiantRepositoryMemoire();

        Etudiant e1 = new Etudiant("E1", "Imrane", 15.5, 17);
        Etudiant e2 = new Etudiant("E2", "Sara", 16.8, 16);

       
        repo.save(e1);
        repo.save(e2);

       
        System.out.println(repo.findById("E1"));
        System.out.println(repo.findById("E3")); 

        
        repo.deleteById("E2");
        System.out.println(repo.findById("E2")); 
    }
}
