public class Zoo {
    // Attributs
    // Le zoo va contenir 25 animaux maximum [cite: 16]
    Animal[] animals = new Animal[25];
    String name;
    String city;
    int nbrCages;

    // Compteur pour le nombre actuel d'animaux (utile pour l'ajout)
    int nbrAnimals = 0;

    // Constructeur Paramétré (Instruction 6 & 7)
    public Zoo(String name, String city, int nbrCages) {
        this.name = name;
        this.city = city;
        this.nbrCages = nbrCages;
    }

    // Constructeur par défaut
    public Zoo() {
    }

    // Méthode displayZoo() (Instruction 8)
    // Permet d’afficher la valeur des attributs d’un zoo(name, city et nbrCages)
    public void displayZoo() {
        System.out.println("--- Zoo Information ---");
        System.out.println("Name: " + this.name);
        System.out.println("City: " + this.city);
        System.out.println("Number of Cages: " + this.nbrCages);
        System.out.println("-------------------------");
    }

    // Surcharge de toString() (Instruction 9)
    // Permet d'afficher correctement l'objet avec System.out.println(zoo)
    @Override
    public String toString() {
        return "Zoo [Name: " + this.name +
                ", City: " + this.city +
                ", Nbr Cages: " + this.nbrCages +
                ", Nbr Animals: " + this.nbrAnimals + "]";
    }

    // Méthode d'aide pour l'ajout d'animaux (non requise, mais utile)
    public boolean addAnimal(Animal animal) {
        if (nbrAnimals < nbrCages) {
            this.animals[nbrAnimals] = animal;
            nbrAnimals++;
            return true;
        } else {
            System.out.println("Le zoo est plein! Impossible d'ajouter l'animal.");
            return false;
        }
    }
}