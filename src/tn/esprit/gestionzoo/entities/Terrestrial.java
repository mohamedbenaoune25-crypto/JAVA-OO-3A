package tn.esprit.gestionzoo.entities;

// Instruction 20: Un animal terrestre est caractérisé par ''nbrLegs'' (int)
public class Terrestrial extends Animal {
    private int nbrLegs;

    // Constructeur par défaut (Instruction 21)
    public Terrestrial() {
    }

    // Constructeur Paramétré (Instruction 22)
    public Terrestrial(String family, String name, int age, boolean isMammal, int nbrLegs) {
        // Appel explicite au constructeur de la classe mère
        super(family, name, age, isMammal);
        this.nbrLegs = nbrLegs;
    }

    // --- Getters et Setters ---
    public int getNbrLegs() {
        return nbrLegs;
    }

    public void setNbrLegs(int nbrLegs) {
        this.nbrLegs = nbrLegs;
    }

    // Redéfinition de toString() (Instruction 23)
    @Override
    public String toString() {
        return super.toString() + ", Nbr Legs: " + this.nbrLegs;
    }
}