import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {

        // =================================================
        // 1. GESTION DES EMPLOYÉS (ArrayList)
        // =================================================
        System.out.println("=================================================");
        System.out.println("         GESTION DES EMPLOYÉS (ArrayList)");
        System.out.println("=================================================");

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

        // Test d'égalité/doublon (ID=101, Nom="Dupont")
        Employe eDoublon = new Employe(101, "Dupont", "Marc", "Logistique", 3);
        societe.ajouterEmploye(eDoublon);

        societe.displayEmploye();

        // --- Tests de Recherche Employé ---
        System.out.println("\n--- Tests de Recherche Employé ---");
        System.out.println("Recherche par Nom 'Martin': " + societe.rechercherEmploye("Martin"));
        System.out.println("Recherche par Nom 'Zouiten': " + societe.rechercherEmploye("Zouiten"));

        // --- Tri par ID (Comparable) ---
        societe.trierEmployeParId();
        societe.displayEmploye();

        // --- Tri par NomDepartement et Grade (Comparator) ---
        societe.trierEmployeParNomDepartementEtGrade();
        societe.displayEmploye();

        // --- Suppression Employé ---
        societe.supprimerEmploye(e3); // Supprime l'employé ID 103
        System.out.println("\nAprès suppression de l'employé 103 :");
        societe.displayEmploye();

        // =================================================
        // 2. GESTION DES DÉPARTEMENTS (HashSet)
        // =================================================
        System.out.println("\n\n=================================================");
        System.out.println("     GESTION DES DÉPARTEMENTS (HashSet/TreeSet)");
        System.out.println("=================================================");

        DepartementHashSet societeDepartement = new DepartementHashSet();

        // Création des départements
        Departement d1 = new Departement(30, "Commercial", 10);
        Departement d2 = new Departement(10, "Informatique", 5);
        Departement d3 = new Departement(20, "RH", 8);

        // Ajout des départements
        societeDepartement.ajouterDepartement(d1);
        societeDepartement.ajouterDepartement(d2);
        societeDepartement.ajouterDepartement(d3);

        // Ajout d'un doublon (ID=10, Nom="Informatique")
        Departement dDoublonDept = new Departement(10, "Informatique", 99);
        societeDepartement.ajouterDepartement(dDoublonDept); // Devrait être refusé par HashSet

        societeDepartement.displayDepartement();

        // --- Tests de Recherche Département ---
        System.out.println("\n--- Tests de Recherche Département ---");
        System.out.println("Recherche par Nom 'RH': " + societeDepartement.rechercherDepartement("RH"));
        System.out.println("Recherche par objet d1 (Commercial): " + societeDepartement.rechercherDepartement(d1));

        // --- Tri par ID (TreeSet) ---
        System.out.println("\n--- Tri par ID (TreeSet) ---");
        TreeSet<Departement> departementsTries = societeDepartement.trierDepartementById();
        // Affichage du TreeSet trié
        for (Departement d : departementsTries) {
            System.out.println(d);
        }

        // --- Suppression Département ---
        societeDepartement.supprimerDepartement(d2); // Supprime le département ID 10
        System.out.println("\nAprès suppression du département 10 :");
        societeDepartement.displayDepartement();
    }
}