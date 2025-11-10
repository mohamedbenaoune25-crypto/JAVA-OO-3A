package tn.esprit.gestionzoo.entities;

public class Dolphin extends Aquatic {
    private float swimmingSpeed;

    public Dolphin(String family, String name, int age, boolean isMammal, String habitat, float swimmingSpeed) throws InvalidAgeException {
        super(family, name, age, isMammal, habitat);
        setSwimmingSpeed(swimmingSpeed);
    }

    public Dolphin() throws InvalidAgeException {
        super();
        this.swimmingSpeed = 0.0f;
    }

    @Override
    public void swim() {
        System.out.println("Le dauphin " + getName() + " nage rapidement à " + swimmingSpeed + " km/h");
    }

    // Redéfinition de eatMeat pour le dauphin
    @Override
    public void eatMeat(Food meat) {
        if (meat == Food.MEAT) {
            System.out.println("Le dauphin " + getName() + " chasse et mange du poisson à " + swimmingSpeed + " km/h!");
        } else {
            System.out.println("Le dauphin " + getName() + " est carnivore et ne mange que de la viande!");
        }
    }

    public float getSwimmingSpeed() {
        return swimmingSpeed;
    }

    public void setSwimmingSpeed(float swimmingSpeed) {
        if (swimmingSpeed >= 0) {
            this.swimmingSpeed = swimmingSpeed;
        } else {
            System.out.println("Erreur : La vitesse de nage ne peut pas être négative!");
            this.swimmingSpeed = 0.0f;
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", swimmingSpeed=" + swimmingSpeed;
    }
}