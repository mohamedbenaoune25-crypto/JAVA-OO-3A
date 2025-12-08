package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Zoo;

public class Main {
    public static void main(String[] args) {

        // --- 1. Création et tests de validation (Instruction 6, 7, 18) ---

        Animal lion = new Animal("Felidae", "Lion", 5, true);
        Animal elephant = new Animal("Elephantidae", "Elephant", 10, true);
        Animal tiger = new Animal("Felidae", "Tiger", 3, true);
        Animal unknownAnimal = new Animal("Test", "Dragon", 100, false);
        Animal lionCopy = new Animal("Felidae", "Lion", 8, true);

        // Test de validation de l'âge (Instruction 18)
        lion.setAge(-2); // Doit afficher un message d'erreur

        // Zoo créé avec petite capacité pour les tests
        Zoo myZoo = new Zoo("Mon Zoo", "Tunis", 2);

        // Test de validation du nom du Zoo (Instruction 18)
        myZoo.setName(""); // Doit afficher un message d'erreur


        System.out.println("\n=== 2. Test addAnimal() (Instructions 10, 12, 17) ===");

        // Ajout réussi
        System.out.println("Ajout Lion: " + myZoo.addAnimal(lion)); // true
        System.out.println("Ajout Elephant: " + myZoo.addAnimal(elephant)); // true

        // Test de dépassement de la capacité (Zoo plein)
        System.out.println("Ajout Tiger (Zoo plein): " + myZoo.addAnimal(tiger)); // false

        // Test d'unicité (Lion déjà présent)
        System.out.println("Ajout LionCopy (déjà présent): " + myZoo.addAnimal(lionCopy)); // false


        System.out.println("\n=== 3. Test searchAnimal() et displayAnimals() (Instruction 11) ===");

        // Recherche réussie (par nom)
        System.out.println("Recherche Lion (indice): " + myZoo.searchAnimal(lion));

        // Recherche échouée
        System.out.println("Recherche Dragon (indice): " + myZoo.searchAnimal(unknownAnimal)); // -1

        // Affichage de tous les animaux
        myZoo.displayAnimals();


        System.out.println("\n=== 4. Test removeAnimal() (Instruction 13) ===");
        // Suppression réussie
        System.out.println("Suppression Lion: " + myZoo.removeAnimal(lion)); // true

        // Suppression échouée
        System.out.println("Suppression Dragon: " + myZoo.removeAnimal(unknownAnimal)); // false

        // Vérification après suppression (reste Elephant)
        myZoo.displayAnimals();


        System.out.println("\n=== 5. Test isZooFull() et toString() (Instructions 9, 15) ===");

        System.out.println("Zoo plein après suppression? " + myZoo.isZooFull()); // false
        myZoo.addAnimal(tiger); // Ajout pour remplir le zoo
        System.out.println("Zoo plein après nouvel ajout? " + myZoo.isZooFull()); // true

        // Test de toString() (affichage direct)
        System.out.println("Info Zoo (toString): " + myZoo);


        System.out.println("\n=== 6. Test comparerZoo() (Instruction 16) ===");

        Zoo smallZoo = new Zoo("Small Zoo", "Sfax", 5);
        smallZoo.addAnimal(elephant); // 1 animal

        Zoo plusGrand = Zoo.comparerZoo(myZoo, smallZoo);
        System.out.println("Le zoo avec le plus d'animaux est: " + plusGrand.getName()); // myZoo (2 animaux)
    }
}