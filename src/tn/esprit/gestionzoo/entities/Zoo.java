package tn.esprit.gestionzoo.entities;

// Importation nécessaire pour les animaux (bien que dans le même package, c'est une bonne pratique)
// import tn.esprit.gestionzoo.entities.Animal;

public class Zoo {

    // Constante statique pour la taille maximale du tableau d'animaux (25 - Instruction 14)
    public static final int MAX_ANIMALS = 25;

    // Attributs privés (Encapsulation - Instruction 18)
    // Le tableau 'animals' est de type Animal[], capable de contenir toutes les sous-classes (Terrestrial, Aquatic, etc.)
    private Animal[] animals = new Animal[MAX_ANIMALS];
    private String name;
    private String city;

    // nbrCages est final (Instruction 14)
    final private int nbrCages;

    // Compteur d'animaux (Instruction 10)
    private int animalCount = 0;

    // Constructeur Paramétré (Instruction 6 & 14)
    public Zoo(String name, String city, int nbrCages) {
        // Utilisation du setter pour la validation du nom (Instruction 18)
        this.setName(name);
        this.city = city;
        // Initialisation de la constante final
        this.nbrCages = nbrCages;
    }

    // Constructeur par défaut (ajouté pour la flexibilité)
    public Zoo() {
        this.name = "Default Zoo";
        this.city = "Unknown";
        this.nbrCages = 5;
    }

    // --- Méthodes de Gestion (Instructions 10, 11, 13, 15, 16, 17) ---

    // Instruction 15 : Vérifie si le zoo est plein
    public boolean isZooFull() {
        return animalCount >= nbrCages;
    }

    // Instruction 11 : Affiche les animaux du zoo
    public void displayAnimals() {
        System.out.println("Animaux du zoo " + name + ":");
        for (int i = 0; i < animalCount; i++) {
            // Utilise la méthode toString() de l'objet Animal/sous-classe
            System.out.println((i + 1) + ". " + animals[i]);
        }
    }

    // Instruction 11 : Cherche un animal par son nom
    public int searchAnimal(Animal animal) {
        for (int i = 0; i < animalCount; i++) {
            // Comparaison des noms des animaux (Instruction 11)
            if (animals[i].getName().equals(animal.getName())) {
                return i; // trouvé
            }
        }
        return -1; // non trouvé
    }

    // Instruction 10, 12, 17 : Ajoute un animal avec vérifications
    public boolean addAnimal(Animal animal) {
        // 1. Vérifier si l'animal existe déjà (unicité - Instruction 12)
        if (searchAnimal(animal) != -1) {
            System.out.println("Animal '" + animal.getName() + "' est déjà présent!");
            return false;
        }

        // 2. Vérifier si le zoo est plein (Instruction 12 & 17 utilisant isZooFull())
        if (isZooFull()) {
            System.out.println("Zoo plein! Impossible d'ajouter '" + animal.getName() + "'.");
            return false;
        }

        // Ajouter l'animal case par case (Instruction 10)
        animals[animalCount] = animal;
        animalCount++;
        return true;
    }

    // Instruction 13 : Supprime un animal
    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);

        if (index == -1) {
            return false; // animal non trouvé
        }

        // Décaler les animaux pour combler le vide
        for (int i = index; i < animalCount - 1; i++) {
            animals[i] = animals[i + 1];
        }

        // Mettre la dernière case à null
        animals[animalCount - 1] = null;

        animalCount--;
        return true;
    }

    // Instruction 16 : Méthode statique pour comparer deux zoos
    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        // Renvoie le Zoo avec le plus d'animaux
        if (z1.animalCount >= z2.animalCount) {
            return z1;
        } else {
            return z2;
        }
    }

    // --- Getters et Setters (Instruction 18) ---

    public String getName() {
        return name;
    }

    // Setter pour le nom avec validation (Instruction 18)
    public void setName(String name) {
        // Le nom d'un Zoo ne doit pas être vide
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Erreur: Le nom du Zoo ne peut pas être vide. La valeur n'a pas été modifiée.");
        }
    }

    public String getCity() {
        return city;
    }

    public int getNbrCages() {
        return nbrCages;
    }

    public int getAnimalCount() {
        return animalCount;
    }

    // --- Méthodes d'Affichage (Instructions 8, 9) ---

    // Instruction 8 : Affiche les attributs principaux
    public void displayZoo() {
        System.out.println("--- Zoo Information ---");
        System.out.println("Name: " + this.name);
        System.out.println("City: " + this.city);
        System.out.println("Number of Cages: " + this.nbrCages);
        System.out.println("-------------------------");
    }

    // Surcharge de toString() (Instruction 9)
    @Override
    public String toString() {
        return "Zoo [Name: " + this.name +
                ", City: " + this.city +
                ", Nbr Cages: " + this.nbrCages +
                ", Nbr Animals: " + this.animalCount + "]";
    }
}