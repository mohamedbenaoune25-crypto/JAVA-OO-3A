package tn.esprit.gestionzoo.entities;

// Instruction 20: Un pingouin est caractérisé par ''swimmingDepth'' (float)
public class Penguin extends Aquatic {
    private float swimmingDepth;

    // Constructeur par défaut (Instruction 21)
    public Penguin() {
    }

    // Constructeur Paramétré (Instruction 22)
    public Penguin(String family, String name, int age, boolean isMammal, String habitat, float swimmingDepth) {
        // Appel explicite au constructeur de la classe mère (Aquatic)
        super(family, name, age, isMammal, habitat);
        this.swimmingDepth = swimmingDepth;
    }

    // --- Getters et Setters ---
    public float getSwimmingDepth() {
        return swimmingDepth;
    }

    public void setSwimmingDepth(float swimmingDepth) {
        this.swimmingDepth = swimmingDepth;
    }

    // Redéfinition de toString() (Instruction 23)
    @Override
    public String toString() {
        // Appeler la méthode toString() de la classe mère (Aquatic)
        return super.toString() + ", Swimming Depth: " + this.swimmingDepth + " meters";
    }
}