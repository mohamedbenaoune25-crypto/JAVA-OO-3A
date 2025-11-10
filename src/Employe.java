public class Employe implements Comparable<Employe> {
    private int id;
    private String nom;
    private String prenom;
    private String nomDepartement;
    private int grade;

    // Constructeur sans paramètre
    public Employe() {
    }

    // Constructeur avec tous les paramètres
    public Employe(int id, String nom, String prenom, String nomDepartement, int grade) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.nomDepartement = nomDepartement;
        this.grade = grade;
    }

    // --- Getters ---
    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNomDepartement() {
        return nomDepartement;
    }

    public int getGrade() {
        return grade;
    }

    // --- Setters ---
    public void setId(int id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setNomDepartement(String nomDepartement) {
        this.nomDepartement = nomDepartement;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    // --- Redéfinition de la méthode toString ---
    @Override
    public String toString() {
        return "Employe{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", nomDepartement='" + nomDepartement + '\'' +
                ", grade=" + grade +
                '}';
    }

    // --- Redéfinition de la méthode equals (égalité par id et nom) ---
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employe employe = (Employe) o;
        // On teste l'égalité sur l'id et le nom
        return id == employe.id && nom.equals(employe.nom);
    }

    // Il est recommandé de redéfinir hashCode si on redéfinit equals
    // Ceci est essentiel pour les collections basées sur le hachage (ex: HashMap, HashSet)
    @Override
    public int hashCode() {
        // Un hashCode basé sur l'id et le nom (comme pour equals)
        return 31 * id + nom.hashCode();
    }

    // --- Implémentation de Comparable (pour trier par ID) ---
    @Override
    public int compareTo(Employe autreEmploye) {
        // Tri ascendant par ID
        return Integer.compare(this.id, autreEmploye.id);
    }
}