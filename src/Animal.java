public class Animal {
    // Attributs
    String family;
    String name;
    int age;
    boolean isMammal;

    // Constructeur Paramétré (Instruction 6 & 7)
    public Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        this.age = age;
        this.isMammal = isMammal;
    }

    // Constructeur par défaut (ajouté pour la flexibilité)
    public Animal() {
    }

    // Surcharge de toString() (Instruction 9)
    // Permet d'afficher correctement l'objet avec System.out.println(animal)
    @Override
    public String toString() {
        return "Animal [Name: " + this.name +
                ", Family: " + this.family +
                ", Age: " + this.age +
                ", Is Mammal: " + this.isMammal + "]";
    }
}