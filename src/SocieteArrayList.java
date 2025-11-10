import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SocieteArrayList implements IGestion<Employe> {

    // Utilisation d'une List pour stocker les employés
    private List<Employe> listeEmployes;

    public SocieteArrayList() {
        // Initialisation de l'ArrayList
        this.listeEmployes = new ArrayList<>();
    }

    @Override
    public void ajouterEmploye(Employe employe) {
        // Vérifie si l'employé existe déjà (en utilisant la méthode equals de Employe)
        if (rechercherEmploye(employe)) {
            System.out.println("L'employé (ID: " + employe.getId() + ", Nom: " + employe.getNom() + ") existe déjà et n'a pas été ajouté.");
        } else {
            this.listeEmployes.add(employe);
            System.out.println("L'employé (ID: " + employe.getId() + ") a été ajouté avec succès.");
        }
    }

    // Rechercher par nom (méthode non surchargée)
    @Override
    public boolean rechercherEmploye(String nom) {
        for (Employe e : this.listeEmployes) {
            if (e.getNom().equals(nom)) {
                return true; // Trouvé
            }
        }
        return false; // Non trouvé
    }

    // Rechercher par objet Employe (méthode surchargée)
    @Override
    public boolean rechercherEmploye(Employe employe) {
        // Utilise la méthode equals de l'ArrayList, qui elle-même utilise
        // la méthode equals redéfinie dans la classe Employe (ID + Nom).
        return this.listeEmployes.contains(employe);
    }

    @Override
    public void supprimerEmploye(Employe employe) {
        // Utilise la méthode equals de l'ArrayList
        if (this.listeEmployes.remove(employe)) {
            System.out.println("L'employé (ID: " + employe.getId() + ", Nom: " + employe.getNom() + ") a été supprimé.");
        } else {
            System.out.println("L'employé n'a pas été trouvé pour la suppression.");
        }
    }

    @Override
    public void displayEmploye() {
        if (this.listeEmployes.isEmpty()) {
            System.out.println("La liste des employés est vide.");
            return;
        }
        System.out.println("\n--- Liste des Employés ---");
        for (Employe e : this.listeEmployes) {
            System.out.println(e);
        }
        System.out.println("--------------------------");
    }

    @Override
    public void trierEmployeParId() {
        // Utilise la méthode Collections.sort() qui se base sur l'implémentation
        // de l'interface Comparable<Employe> dans la classe Employe (tri par ID)
        Collections.sort(this.listeEmployes);
        System.out.println("Liste des employés triée par ID (Comparable).");
    }

    @Override
    public void trierEmployeParNomDepartementEtGrade() {
        // Tri personnalisé en utilisant un Comparator
        // Ordre : NomDépartement (ascendant), puis Grade (ascendant)
        Collections.sort(this.listeEmployes, new Comparator<Employe>() {
            @Override
            public int compare(Employe e1, Employe e2) {
                // 1. Comparaison par Nom de Département (String)
                int cmpDepartement = e1.getNomDepartement().compareTo(e2.getNomDepartement());

                if (cmpDepartement != 0) {
                    return cmpDepartement;
                }

                // 2. Si les départements sont égaux, comparaison par Grade (int)
                return Integer.compare(e1.getGrade(), e2.getGrade());
            }
        });
        System.out.println("Liste des employés triée par Nom de Département puis par Grade (Comparator).");
    }
}