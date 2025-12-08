package tn.esprit.gestionzoo.entities;

// Instruction 20: Un dauphin est caractérisé par ''swimmingSpeed'' (float)
public class Dolphin extends Aquatic {
    private float swimmingSpeed;

    // Constructeur par défaut (Instruction 21)
    public Dolphin() {
    }

    // Constructeur Paramétré (Instruction 22)
    public Dolphin(String family, String name, int age, boolean isMammal, String habitat, float swimmingSpeed) {
        // Appel explicite au constructeur de la classe mère (Aquatic)
        super(family, name, age, isMammal, habitat);
        this.swimmingSpeed = swimmingSpeed;
    }

    // --- Getters et Setters ---
    public float getSwimmingSpeed() {
        return swimmingSpeed;
    }

    public void setSwimmingSpeed(float swimmingSpeed) {
        this.swimmingSpeed = swimmingSpeed;
    }

    // Redéfinition de toString() (Instruction 23)
    @Override
    public String toString() {
        // Appeler la méthode toString() de la classe mère (Aquatic)
        return super.toString() + ", Swimming Speed: " + this.swimmingSpeed + " km/h";
    }

    // Surcharge/Redéfinition de la méthode swim() (Instruction 24)
    @Override
    public void swim() {
        System.out.println("This dolphin is swimming."); //
    }
}