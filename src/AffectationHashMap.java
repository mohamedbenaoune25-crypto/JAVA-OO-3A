import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Comparator;
import java.util.Set;

public class AffectationHashMap {

    // Collection dynamique de pairs clé-valeur : Employe -> Departement
    // La clé (Employe) est unique, garantissant qu'un employé n'est affecté qu'à un seul département.
    private Map<Employe, Departement> affectations;

    public AffectationHashMap() {
        // Instruction 1 : Utilisation de HashMap pour un stockage non trié.
        this.affectations = new HashMap<>();
    }

    // Instruction 2 : Ajouter un employé et son département
    public void ajouterEmployeDepartement(Employe e, Departement d) {
        // La méthode put() remplace la valeur si la clé (Employe) existe déjà
        // grâce à la redéfinition de equals/hashCode dans Employe.
        // Cela garantit qu'un employé n'est affecté qu'à UN SEUL département.
        this.affectations.put(e, d);
        System.out.println("Affectation ajoutée/mise à jour : " + e.getNom() + " -> " + d.getNomDepartement());
    }

    // Instruction 3 : Afficher l'ensemble des employés et leurs départements
    public void afficherEmployesEtDepartements() {
        if (this.affectations.isEmpty()) {
            System.out.println("Aucune affectation à afficher.");
            return;
        }
        System.out.println("\n--- Affichage Employés et Départements ---");
        // Parcours du Map via son entrySet()
        for (Map.Entry<Employe, Departement> entry : this.affectations.entrySet()) {
            System.out.println("Employé: " + entry.getKey().getNom() + " " + entry.getKey().getPrenom() +
                    " | Département: " + entry.getValue().getNomDepartement());
        }
        System.out.println("----------------------------------------");
    }

    // Instruction 4 : Supprimer un employé de la collection
    public void supprimerEmploye(Employe e) {
        // Supprime l'entrée complète (Employe et Departement) si la clé Employe existe.
        if (this.affectations.remove(e) != null) {
            System.out.println("Employé " + e.getNom() + " supprimé des affectations.");
        } else {
            System.out.println("Employé " + e.getNom() + " non trouvé pour suppression.");
        }
    }

    // Instruction 5 : Supprimer un employé 'e' travaillant dans un département 'd'
    // La méthode HashMap.remove(key, value) vérifie si la clé est présente *ET*
    // si la valeur associée est égale à 'd' (utilise equals() sur la valeur).
    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        // Si l'employé 'e' est la clé, et que sa valeur est 'd' (égalité selon Departement.equals()),
        // alors la paire est supprimée.
        if (this.affectations.remove(e, d)) {
            System.out.println("Affectation supprimée : " + e.getNom() + " dans " + d.getNomDepartement());
        } else {
            System.out.println("Affectation non trouvée ou l'employé est affecté à un autre département.");
        }
    }

    // Instruction 6 : Afficher la liste des employés (les clés du Map)
    public void afficherEmployes() {
        Set<Employe> employes = this.affectations.keySet();
        if (employes.isEmpty()) {
            System.out.println("La liste des employés affectés est vide.");
            return;
        }
        System.out.println("\n--- Liste des Employés Affectés (Clés) ---");
        for (Employe e : employes) {
            System.out.println(e);
        }
        System.out.println("------------------------------------------");
    }

    // Instruction 7 : Afficher la liste des départements (les valeurs du Map)
    // Note : Une valeur peut apparaître plusieurs fois si plusieurs employés y sont affectés
    public void afficherDepartements() {
        if (this.affectations.values().isEmpty()) {
            System.out.println("La liste des départements affectés est vide.");
            return;
        }
        System.out.println("\n--- Liste des Départements Affectés (Valeurs) ---");
        // Utilisation de values() pour obtenir une Collection des départements
        for (Departement d : this.affectations.values()) {
            System.out.println(d);
        }
        System.out.println("-------------------------------------------------");
    }

    // Instruction 8 : Tester l'existence d'un employé 'e' (vérifie l'existence de la clé)
    public boolean rechercherEmploye(Employe e) {
        return this.affectations.containsKey(e);
    }

    // Instruction 9 : Tester l'existence d'un département 'd' (vérifie l'existence de la valeur)
    public boolean rechercherDepartement(Departement d) {
        return this.affectations.containsValue(d);
    }

    // Instruction 10 : Retourner une collection de type TreeMap (triée par la clé Employe, donc par ID)
    public TreeMap<Employe, Departement> trierMap() {
        // Construction d'un TreeMap à partir du HashMap existant.
        // Le tri est assuré par l'implémentation de Comparable<Employe> dans la classe Employe (tri par ID).
        TreeMap<Employe, Departement> treeMapTrie = new TreeMap<>(this.affectations);
        System.out.println("\n--- Collection TreeMap triée par Employe ID ---");
        return treeMapTrie;
    }
}