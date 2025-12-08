package tn.esprit.gestionzoo.entities;

public class Animal {
    // Attributs privés
    private String family;
    private String name;
    private int age;
    private boolean isMammal;

    // Constructeur Paramétré
    public Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        this.setAge(age); // Utilisation du setter pour la validation
        this.isMammal = isMammal;
    }

    // Constructeur par défaut (nécessaire pour les classes filles sans appel super() explicite)
    public Animal() {
    }

    // --- Getters et Setters ---
    public String getFamily() {
        return family;
    }

    public void setFamily(String family) {
        this.family = family;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    // Setter avec validation (Instruction 18)
    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Erreur: L'âge ne peut pas être négatif.");
        }
    }

    public boolean isMammal() {
        return isMammal;
    }

    public void setMammal(boolean mammal) {
        isMammal = mammal;
    }

    // Surcharge de toString()
    @Override
    public String toString() {
        return "Animal [Name: " + this.name +
                ", Family: " + this.family +
                ", Age: " + this.age +
                ", Is Mammal: " + this.isMammal + "]";
    }
}