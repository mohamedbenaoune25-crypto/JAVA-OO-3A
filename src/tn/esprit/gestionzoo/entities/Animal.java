package tn.esprit.gestionzoo.entities;

public class Animal {
    // Attributs privés (Encapsulation - Instruction 18)
    private String family;
    private String name;
    private int age;
    private boolean isMammal;

    // Constructeur Paramétré (Instruction 6)
    public Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        // Utilisation du setter pour la validation de l'âge
        this.setAge(age);
        this.isMammal = isMammal;
    }

    // Constructeur par défaut
    public Animal() {
    }

    // --- Getters et Setters (Instruction 18) ---

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Setter pour l'âge avec validation (Instruction 18)
    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Erreur: L'âge ne peut pas être négatif. La valeur n'a pas été modifiée.");
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFamily() {
        return family;
    }

    public void setFamily(String family) {
        this.family = family;
    }

    public boolean isMammal() {
        return isMammal;
    }

    public void setMammal(boolean mammal) {
        isMammal = mammal;
    }

    // Surcharge de toString() (Instruction 9)
    @Override
    public String toString() {
        return "Animal [Name: " + this.name +
                ", Family: " + this.family +
                ", Age: " + this.age +
                ", Is Mammal: " + this.isMammal + "]";
    }
}