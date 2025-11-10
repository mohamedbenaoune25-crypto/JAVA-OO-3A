package tn.esprit.gestionzoo.entities;

public class Terrestrial extends Animal implements Omnivore<Food> {
    private int nbrLegs;

    public Terrestrial(String family, String name, int age, boolean isMammal, int nbrLegs) throws InvalidAgeException {
        super(family, name, age, isMammal);
        setNbrLegs(nbrLegs);
    }

    public Terrestrial() throws InvalidAgeException {
        super("", "", 0, false);
        this.nbrLegs = 0;
    }

    // Instruction 37 : Implémentation des interfaces Omnivore, Carnivore et Herbivore

    @Override
    public void eatMeat(Food meat) {
        if (meat == Food.MEAT || meat == Food.BOTH) {
            System.out.println(getName() + " mange de la viande avec ses " + nbrLegs + " pattes");
        } else {
            System.out.println(getName() + " refuse cette nourriture (viande requise)");
        }
    }

    @Override
    public void eatPlant(Food plant) {
        if (plant == Food.PLANT || plant == Food.BOTH) {
            System.out.println(getName() + " mange des plantes avec ses " + nbrLegs + " pattes");
        } else {
            System.out.println(getName() + " refuse cette nourriture (plantes requises)");
        }
    }

    @Override
    public void eatPlantAndMeat(Food food) {
        if (food == Food.BOTH) {
            System.out.println(getName() + " mange un mélange de plantes et de viande (omnivore)");
        } else {
            System.out.println(getName() + " préfère un mélange de plantes et de viande");
        }
    }

    public int getNbrLegs() {
        return nbrLegs;
    }

    public void setNbrLegs(int nbrLegs) {
        if (nbrLegs >= 0) {
            this.nbrLegs = nbrLegs;
        } else {
            System.out.println("Erreur : Le nombre de pattes ne peut pas être négatif!");
            this.nbrLegs = 0;
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", nbrLegs=" + nbrLegs;
    }
}