package tn.esprit.gestionzoo.entities;

public class Penguin extends Aquatic {
    private float swimmingDepth;

    public Penguin(String family, String name, int age, boolean isMammal, String habitat, float swimmingDepth) throws InvalidAgeException {
        super(family, name, age, isMammal, habitat);
        setSwimmingDepth(swimmingDepth);
    }

    public Penguin() throws InvalidAgeException {
        super();
        this.swimmingDepth = 0.0f;
    }

    @Override
    public void swim() {
        System.out.println("Le pingouin " + getName() + " plonge jusqu'à " + swimmingDepth + " mètres de profondeur");
    }

    // Redéfinition de eatMeat pour le pingouin
    @Override
    public void eatMeat(Food meat) {
        if (meat == Food.MEAT) {
            System.out.println("Le pingouin " + getName() + " pêche et mange du poisson à " + swimmingDepth + " m de profondeur!");
        } else {
            System.out.println("Le pingouin " + getName() + " est carnivore et ne mange que de la viande!");
        }
    }

    public float getSwimmingDepth() {
        return swimmingDepth;
    }

    public void setSwimmingDepth(float swimmingDepth) {
        if (swimmingDepth >= 0) {
            this.swimmingDepth = swimmingDepth;
        } else {
            System.out.println("Erreur : La profondeur de nage ne peut pas être négative!");
            this.swimmingDepth = 0.0f;
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", swimmingDepth=" + swimmingDepth;
    }
}