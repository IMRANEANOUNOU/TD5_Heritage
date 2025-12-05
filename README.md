# TD5 - Héritage en Java

Ce projet est une collection d'exercices Java illustrant les concepts d'héritage et de programmation orientée objet.

## Structure du Projet

Le projet est organisé en plusieurs packages, chacun couvrant un aspect spécifique de l'héritage en Java :

### td5.banque
- Gestion de comptes bancaires avec héritage
- Classes principales : `Compte`, `CompteCourant`, `CompteEpargne`
- Classe de test : `TestBanque`

### td5.devices
- Gestion d'appareils électroniques avec héritage
- Classes principales : `Appareil`, `Imprimante`, `Scanner`
- Classe de test : `TestAppareils`

### td5.formes
- Gestion de formes géométriques avec héritage
- Classes principales : `Forme`, `Rectangle`, `Carré`, `Cercle`
- Classe de test : `TestFormes`

### td5.personnes
- Gestion de personnes avec héritage
- Classes principales : `Personne`, `Etudiant`, `Enseignant`
- Classe de test : `TestPersonnes`

### td6.affichage
- Démonstration du polymorphisme avec des objets affichables
- Classes principales : `Affichable`, `Afficheur`, `Cours`, `Personne`, `Produit`

### td6.paiement
- Système de paiement avec différentes méthodes
- Classes principales : `MoyenPaiement`, `PaiementCarteBancaire`, `PaiementPaypal`, `PaiementCompteInterne`
- Classe de test : `TestPaiement`

### td6.repository
- Pattern Repository pour la gestion des données
- Classes principales : `Repository`, `EtudiantRepositoryMemoire`, `Etudiant`
- Classe de test : `TestRepository`

### td6.tasks
- Gestion de tâches avec des écouteurs
- Classes principales : `TaskRunner`, `TaskListener`, `ConsoleTaskListener`
- Classe de test : `TestTask`

### td6.tri
- Algorithmes de tri personnalisés
- Classes principales : `TriParNom`, `TriParAge`, `TriParMoyenne`, `Etudiant`
- Classe de test : `TestTris`

### td6.validation
- Système de validation
- Classes principales : `Validateur`, `ValidateurEmail`
- Classe de test : `TestValidation`

## Comment exécuter

1. Assurez-vous d'avoir Java installé sur votre machine
2. Compilez les fichiers source avec la commande :
   ```
   javac src/td*/*.java src/td*/*/*.java
   ```
3. Exécutez la classe de test souhaitée, par exemple :
   ```
   java td5.banque.TestBanque
   ```

## Auteur

Ce projet a été réalisé dans le cadre d'un TD sur l'héritage en Java.
