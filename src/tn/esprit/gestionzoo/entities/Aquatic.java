package tn.esprit.gestionzoo.entities;

// Instruction 20: Un animal aquatique est caractérisé par ''habitat'' (String)
public class Aquatic extends Animal {
    private String habitat;

    // Constructeur par défaut (Instruction 21)
    public Aquatic() {
    }

    // Constructeur Paramétré (Instruction 22)
    // Il doit appeler le constructeur de la classe mère (Animal)
    public Aquatic(String family, String name, int age, boolean isMammal, String habitat) {
        // Correction de l'erreur: Appel explicite au constructeur de la classe mère
        super(family, name, age, isMammal);
        this.habitat = habitat;
    }

    // --- Getters et Setters ---
    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    // Redéfinition de toString() (Instruction 23)
    @Override
    public String toString() {
        // Appeler la méthode toString() de la classe mère pour inclure les attributs communs
        return super.toString() + ", Habitat: " + this.habitat;
    }

    // Méthode swim() (Instruction 24)
    public void swim() {
        System.out.println("This aquatic animal is swimming."); //
    }
}