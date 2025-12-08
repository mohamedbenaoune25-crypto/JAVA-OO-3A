package tn.esprit.gestionzoo.main;

// Importation de toutes les classes entités (Instruction 19)
import tn.esprit.gestionzoo.entities.*;

public class Main {
    public static void main(String[] args) {

        // --- Création des Entités pour les tests ---

        // Animaux de base (Instruction 7)
        Animal lion = new Animal("Felidae", "Lion", 5, true);
        Animal elephant = new Animal("Elephantidae", "Elephant", 10, true);
        Animal tiger = new Animal("Felidae", "Tiger", 3, true);
        Animal unknownAnimal = new Animal("Test", "Dragon", 100, false);

        // Test de validation (Instruction 18)
        lion.setAge(-2); // Doit afficher une erreur

        // Zoo créé avec petite capacité pour les tests (Instruction 14)
        Zoo myZoo = new Zoo("Mon Zoo", "Tunis", 2);

        // Zoo pour la comparaison
        Zoo smallZoo = new Zoo("Small Zoo", "Sfax", 5);

        // Nouvelles entités héritées (Prosit 5 - Instructions 21, 22)
        Terrestrial dog = new Terrestrial("Canidae", "Rex", 4, true, 4);
        Aquatic fish = new Aquatic("Teleostei", "Nemo", 1, false, "Ocean");
        Dolphin flipper = new Dolphin("Delphinidae", "Flipper", 15, true, "Warm Ocean", 40.5f);
        Penguin skipper = new Penguin("Spheniscidae", "Skipper", 5, false, "Antarctica", 25.0f);


        System.out.println("\n=== A. Tests d'Encapsulation et Zoo (P2-P4) ===");

        // Test addAnimal() (Instruction 10, 12, 17)
        System.out.println("Ajout Lion: " + myZoo.addAnimal(lion)); // true
        System.out.println("Ajout Elephant: " + myZoo.addAnimal(elephant)); // true
        System.out.println("Ajout Tiger (Zoo plein): " + myZoo.addAnimal(tiger)); // false

        // Test removeAnimal() (Instruction 13)
        System.out.println("Suppression Lion: " + myZoo.removeAnimal(lion)); // true
        System.out.println("Suppression Dragon: " + myZoo.removeAnimal(unknownAnimal)); // false

        // Vérification après suppression
        myZoo.displayAnimals(); // Instruction 11

        // Test toString() et isZooFull() (Instruction 9, 15)
        System.out.println("Zoo plein? " + myZoo.isZooFull()); // false (1 animal pour 2 cages)
        myZoo.addAnimal(dog); // Ajout pour remplir
        System.out.println("Info Zoo (toString): " + myZoo);
        System.out.println("Zoo plein? " + myZoo.isZooFull()); // true (2 animaux pour 2 cages)

        // Test comparerZoo() (Instruction 16)
        smallZoo.addAnimal(fish); // 1 animal
        Zoo plusGrand = Zoo.comparerZoo(myZoo, smallZoo);
        System.out.println("Le zoo avec le plus d'animaux est: " + plusGrand.getName());


        System.out.println("\n=== B. Tests d'Héritage et Polymorphisme (P5) ===");

        // Test toString() des classes filles (Instruction 23)
        System.out.println("Terrestrial (Dog): " + dog);
        System.out.println("Dolphin: " + flipper);
        System.out.println("Penguin: " + skipper);


        System.out.println("\n=== C. Tests swim() (Instruction 24) ===");

        // 1. Appel de swim() pour Aquatic
        fish.swim();

        // 2. Appel de swim() pour Dolphin (version surchargée)
        flipper.swim();

        // 3. Appel de swim() pour Penguin (hérite de Aquatic)
        skipper.swim();

        // Remarque sur l'Instruction 24 : Dolphin a sa propre implémentation,
        // tandis que Penguin utilise celle de Aquatic.
    }
}