import java.util.TreeSet;
import java.util.Map; // Nécessaire pour Map.Entry
import java.util.TreeMap; // Nécessaire pour l'instruction 10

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
        societe.ajouterEmploye(eDoublon); // Devrait être refusé par equals(ID + Nom)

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

        // =================================================
        // 3. GESTION DES AFFECTATIONS (HashMap - Prosit 11)
        // =================================================
        System.out.println("\n\n=================================================");
        System.out.println("      GESTION DES AFFECTATIONS (HashMap - MAP)");
        System.out.println("=================================================");

        AffectationHashMap affectationMap = new AffectationHashMap();

        // Employés et Départements utilisés pour les tests de la Map
        Employe emp1 = new Employe(201, "Smith", "Alice", "Marketing", 1);
        Employe emp2 = new Employe(202, "Jones", "Bob", "Ventes", 2);
        Employe emp3 = new Employe(203, "Brown", "Charlie", "RH", 3);

        Departement depMkt = new Departement(50, "Marketing", 15);
        Departement depVentes = new Departement(60, "Ventes", 25);
        Departement depRH = new Departement(70, "RH", 12);
        Departement depIT = new Departement(80, "IT", 20);

        // Instruction 3 : Tester l'ajout initial
        affectationMap.ajouterEmployeDepartement(emp1, depMkt);   // 201 -> Marketing
        affectationMap.ajouterEmployeDepartement(emp2, depVentes); // 202 -> Ventes
        affectationMap.ajouterEmployeDepartement(emp3, depRH);     // 203 -> RH

        affectationMap.afficherEmployesEtDepartements();

        // Instruction 3 : Essayer d’ajouter le même employé dans deux départements différents
        System.out.println("\n--- Ajout du même employé (emp1) dans un autre département (depIT) ---");
        // La clé (emp1) est identique, donc le département est remplacé (Marketing -> IT)
        affectationMap.ajouterEmployeDepartement(emp1, depIT);

        affectationMap.afficherEmployesEtDepartements();

        // Observation (Instruction 3) : Que remarquez-vous ?
        System.out.println("\n**Remarque (Instruction 3):** L'ajout de l'employé `emp1` avec un nouveau département (`depIT`)");
        System.out.println("a **remplacé** l'affectation précédente (`depMkt`). Dans un `Map`, chaque clé (ici, l'Employé)");
        System.out.println("doit être unique, garantissant ainsi qu'un employé n'est affecté qu'à un seul département à la fois.");


        // Instruction 8 : Rechercher Employe
        System.out.println("\n--- Recherche Employé ---");
        System.out.println("L'employé emp2 (Jones) existe-t-il? " + affectationMap.rechercherEmploye(emp2)); // true
        // Utilisation de e1 de la partie 1 pour un test "false"
        System.out.println("L'employé e1 (Dupont, ID 101) existe-t-il? " + affectationMap.rechercherEmploye(e1)); // false

        // Instruction 9 : Rechercher Departement
        System.out.println("\n--- Recherche Département ---");
        System.out.println("Le département Ventes existe-t-il? " + affectationMap.rechercherDepartement(depVentes)); // true
        // Utilisation de d1 de la partie 2 pour un test "false"
        System.out.println("Le département Commercial (ID 30) existe-t-il? " + affectationMap.rechercherDepartement(d1)); // false

        // Instruction 6 : Afficher les employés
        affectationMap.afficherEmployes();

        // Instruction 7 : Afficher les départements
        affectationMap.afficherDepartements();

        // Instruction 4 : Suppression d'Employé (supprime l'entrée complète)
        System.out.println("\n--- Suppression Employé (emp3) ---");
        affectationMap.supprimerEmploye(emp3); // Supprime 203 -> RH

        // Instruction 5 : Suppression Employé et Département
        System.out.println("\n--- Suppression Employé + Département ---");
        // Tentative de suppression correcte (emp1 est dans depIT)
        affectationMap.supprimerEmployeEtDepartement(emp1, depIT); // Supprime 201 -> IT
        // Tentative de suppression incorrecte (emp2 n'est pas dans depRH)
        affectationMap.supprimerEmployeEtDepartement(emp2, depRH); // Non trouvée

        // Affichage après suppressions
        System.out.println("\n--- Affichage après suppressions ---");
        affectationMap.afficherEmployesEtDepartements();

        // Instruction 10 : Tri de la Map par Employe ID (TreeMap)
        // Ajout de données pour mieux visualiser le tri
        Employe emp4 = new Employe(205, "White", "David", "Achat", 1);
        Employe emp5 = new Employe(200, "Green", "Eve", "Logistique", 1); // ID 200 est le plus petit
        affectationMap.ajouterEmployeDepartement(emp4, depMkt);
        affectationMap.ajouterEmployeDepartement(emp5, depIT);

        TreeMap<Employe, Departement> mapTrie = affectationMap.trierMap();
        // Affichage du TreeMap trié
        for (Map.Entry<Employe, Departement> entry : mapTrie.entrySet()) {
            System.out.println("Employé ID: " + entry.getKey().getId() + " | Département: " + entry.getValue().getNomDepartement());
        }
        System.out.println("----------------------------------------");
    }
}
