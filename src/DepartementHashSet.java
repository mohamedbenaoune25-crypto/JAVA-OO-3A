import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class DepartementHashSet implements IDepartement<Departement> {

    // Utilisation d'un HashSet pour stocker les départements
    private Set<Departement> listeDepartements;

    public DepartementHashSet() {
        // Initialisation du HashSet
        this.listeDepartements = new HashSet<>();
    }

    @Override
    public void ajouterDepartement(Departement departement) {
        // HashSet.add() utilise equals() pour vérifier les doublons
        if (this.listeDepartements.add(departement)) {
            System.out.println("Le département (ID: " + departement.getId() + ") a été ajouté avec succès.");
        } else {
            System.out.println("Le département (ID: " + departement.getId() + ", Nom: " + departement.getNomDepartement() + ") existe déjà et n'a pas été ajouté.");
        }
    }

    // Rechercher par nom
    @Override
    public boolean rechercherDepartement(String nom) {
        for (Departement d : this.listeDepartements) {
            if (d.getNomDepartement().equalsIgnoreCase(nom)) {
                return true;
            }
        }
        return false;
    }

    // Rechercher par objet Departement
    @Override
    public boolean rechercherDepartement(Departement departement) {
        // Utilise la méthode equals redéfinie dans la classe Departement
        return this.listeDepartements.contains(departement);
    }

    @Override
    public void supprimerDepartement(Departement departement) {
        if (this.listeDepartements.remove(departement)) {
            System.out.println("Le département (ID: " + departement.getId() + ", Nom: " + departement.getNomDepartement() + ") a été supprimé.");
        } else {
            System.out.println("Le département n'a pas été trouvé pour la suppression.");
        }
    }

    @Override
    public void displayDepartement() {
        if (this.listeDepartements.isEmpty()) {
            System.out.println("\nLa liste des départements est vide.");
            return;
        }
        System.out.println("\n--- Liste des Départements (stockage non ordonné par HashSet) ---");
        // Utilisation d'un Iterator pour parcourir le HashSet
        Iterator<Departement> it = this.listeDepartements.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        System.out.println("---------------------------------------------------------------");
    }

    @Override
    public TreeSet<Departement> trierDepartementById() {
        // Création d'un TreeSet à partir du HashSet.
        // Le TreeSet trie automatiquement les éléments car Departement implémente Comparable.
        TreeSet<Departement> treeSetTrie = new TreeSet<>(this.listeDepartements);
        System.out.println("\nListe des départements triée par ID (TreeSet) :");
        return treeSetTrie;
    }
}