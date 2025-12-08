public class Zoo {
    // Constante pour la taille maximale du tableau d'animaux (25)
    public static final int MAX_ANIMALS = 25; // [cite: 21]

    // Attributs
    Animal[] animals = new Animal[MAX_ANIMALS];
    String name;
    String city;

    // Instruction 14 : nbrCages devient une constante (final)
    final int nbrCages; // [cite: 20, 22]

    // Instruction 10 : Compteur d'animaux
    int animalCount = 0; // [cite: 6]

    // Constructeur Paramétré (mis à jour pour la constante nbrCages)
    public Zoo(String name, String city, int nbrCages) {
        this.name = name;
        this.city = city;
        // La valeur de nbrCages doit être initialisée ici car elle est 'final'
        this.nbrCages = nbrCages; // [cite: 22]
    }

    // Constructeur par défaut (pour l'exemple)
    public Zoo() {
        this.nbrCages = 5; // Valeur par défaut si besoin
    }

    // Instructions 15 : Méthode pour vérifier si le zoo est plein
    public boolean isZooFull() {
        // Le zoo est plein si le nombre d'animaux atteint ou dépasse le nombre de cages [cite: 24]
        return animalCount >= nbrCages; // [cite: 24]
    }

    // Instruction 11 : Méthode pour afficher les animaux du zoo
    public void displayAnimals() { // [cite: 8]
        System.out.println("Animaux du zoo " + name + ":"); // [cite: 12]
        for (int i = 0; i < animalCount; i++) { // [cite: 12]
            // Affiche le numéro et le nom de l'animal [cite: 12]
            System.out.println((i + 1) + ". " + animals[i].name); // [cite: 12]
        }
    }

    // Instruction 11 : Méthode pour chercher un animal par nom
    // Retourne l'indice s'il est trouvé, -1 sinon
    public int searchAnimal(Animal animal) { // [cite: 9]
        for (int i = 0; i < animalCount; i++) { // [cite: 12]
            // On compare les noms des animaux [cite: 9]
            if (animals[i].name.equals(animal.name)) { // [cite: 12]
                return i; // trouvé [cite: 10, 12]
            }
        }
        return -1; // non trouvé [cite: 10, 12]
    }

    // Instruction 10 & 12 : Méthode pour ajouter un animal
    public boolean addAnimal(Animal animal) { // [cite: 4]
        // Instruction 12 : Vérifier si l'animal existe déjà (unicité) [cite: 15]
        if (searchAnimal(animal) != -1) { // [cite: 16]
            System.out.println("Animal déjà présent!"); // [cite: 16]
            return false; // [cite: 16]
        }

        // Instruction 12 & 15 : Vérifier la capacité du zoo [cite: 16]
        if (isZooFull()) { // [cite: 16]
            System.out.println("Zoo plein!"); // [cite: 16]
            return false; // [cite: 16]
        }

        // Ajouter l'animal case par case (Instruction 10) [cite: 5]
        animals[animalCount] = animal; // [cite: 16]
        animalCount++; // [cite: 6, 16]
        return true; // [cite: 4, 16]
    }

    // Instruction 13 : Méthode pour supprimer un animal
    public boolean removeAnimal(Animal animal) { // [cite: 18]
        // Chercher l'indice de l'animal à supprimer [cite: 18]
        int index = searchAnimal(animal); // [cite: 18]

        if (index == -1) { // [cite: 18]
            return false; // animal non trouvé [cite: 18]
        }

        // Décaler les animaux pour combler le vide (décalage vers la gauche) [cite: 18]
        for (int i = index; i < animalCount - 1; i++) { // [cite: 18]
            animals[i] = animals[i + 1]; // [cite: 18]
        }

        // Mettre la dernière case (maintenant la case nbrAnimals - 1) à null [cite: 18]
        animals[animalCount - 1] = null; // [cite: 18]

        animalCount--; // Décrémenter le compteur [cite: 18]
        return true; // Succès de la suppression [cite: 18]
    }

    // Instruction 16 : Méthode statique pour comparer deux zoos
    public static Zoo comparerZoo(Zoo z1, Zoo z2) { // [cite: 26]
        // Retourne le Zoo avec le plus d'animaux [cite: 26]
        if (z1.animalCount >= z2.animalCount) {
            return z1;
        } else {
            return z2;
        }
    }

    // Surcharge de toString() (de l'exercice précédent)
    @Override
    public String toString() {
        return "Zoo [Name: " + this.name +
                ", City: " + this.city +
                ", Nbr Cages: " + this.nbrCages +
                ", Nbr Animals: " + this.animalCount + "]";
    }

    // Méthode displayZoo() (de l'exercice précédent)
    public void displayZoo() {
        System.out.println("--- Zoo Information ---");
        System.out.println("Name: " + this.name);
        System.out.println("City: " + this.city);
        System.out.println("Number of Cages: " + this.nbrCages);
        System.out.println("-------------------------");
    }
}