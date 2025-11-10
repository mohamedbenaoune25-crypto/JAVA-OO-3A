public class Main {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();

        // Création des employés
        Employe e1 = new Employe(101, "Dupont", "Jean", "Informatique", 2);
        Employe e2 = new Employe(105, "Martin", "Sophie", "Commercial", 1);
        Employe e3 = new Employe(103, "Lefevre", "Pierre", "Informatique", 5);
        Employe e4 = new Employe(102, "Bernard", "Alice", "Commercial", 1);

        // Ajout des employés
        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);
        societe.ajouterEmploye(e4);

        // Ajout d'un doublon (ID=101, Nom="Dupont")
        Employe eDoublon = new Employe(101, "Dupont", "Marc", "Logistique", 3);
        societe.ajouterEmploye(eDoublon); // Devrait afficher le message que l'employé existe déjà (car ID+Nom sont les mêmes)

        societe.displayEmploye();

        // --- Tests de recherche ---
        System.out.println("\n--- Tests de Recherche ---");
        System.out.println("Recherche par Nom 'Martin': " + societe.rechercherEmploye("Martin"));
        System.out.println("Recherche par Nom 'Zouiten': " + societe.rechercherEmploye("Zouiten"));
        System.out.println("Recherche par objet e2 (Martin): " + societe.rechercherEmploye(e2));

        // --- Tri par ID (Comparable) ---
        societe.trierEmployeParId();
        societe.displayEmploye();

        // --- Tri par NomDepartement et Grade (Comparator) ---
        societe.trierEmployeParNomDepartementEtGrade();
        societe.displayEmploye();

        // --- Suppression ---
        societe.supprimerEmploye(e3);
        societe.displayEmploye();
    }
}