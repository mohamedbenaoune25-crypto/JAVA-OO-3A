import java.util.Objects;

public class Departement implements Comparable<Departement> {
    private int id;
    private String nomDepartement;
    private int nombreDesEmployes;

    // Constructeur sans paramètre
    public Departement() {
    }

    // Constructeur avec tous les paramètres
    public Departement(int id, String nomDepartement, int nombreDesEmployes) {
        this.id = id;
        this.nomDepartement = nomDepartement;
        this.nombreDesEmployes = nombreDesEmployes;
    }

    // --- Getters ---
    public int getId() {
        return id;
    }

    public String getNomDepartement() {
        return nomDepartement;
    }

    public int getNombreDesEmployes() {
        return nombreDesEmployes;
    }

    // --- Setters ---
    public void setId(int id) {
        this.id = id;
    }

    public void setNomDepartement(String nomDepartement) {
        this.nomDepartement = nomDepartement;
    }

    public void setNombreDesEmployes(int nombreDesEmployes) {
        this.nombreDesEmployes = nombreDesEmployes;
    }

    // --- Redéfinition de la méthode toString ---
    @Override
    public String toString() {
        return "Departement{" +
                "id=" + id +
                ", nomDepartement='" + nomDepartement + '\'' +
                ", nombreDesEmployes=" + nombreDesEmployes +
                '}';
    }

    // --- Redéfinition de la méthode equals (égalité par id et nom) ---
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Departement that = (Departement) o;
        // L'égalité est testée selon l'id et le nom
        return id == that.id && Objects.equals(nomDepartement, that.nomDepartement);
    }

    // Il est obligatoire de redéfinir hashCode avec equals, surtout pour les HashSet
    @Override
    public int hashCode() {
        return Objects.hash(id, nomDepartement);
    }

    // --- Implémentation de Comparable (pour trier par ID dans le TreeSet) ---
    @Override
    public int compareTo(Departement autreDepartement) {
        // Tri ascendant par ID
        return Integer.compare(this.id, autreDepartement.id);
    }
}