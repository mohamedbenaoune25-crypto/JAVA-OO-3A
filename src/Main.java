public class Main {
    public static void main(String[] args) {

        // Préparation : Création d'animaux (Instruction 7)
        Animal lion = new Animal("Felidae", "Lion", 5, true);
        Animal elephant = new Animal("Elephantidae", "Elephant", 10, true);
        Animal tiger = new Animal("Felidae", "Tiger", 3, true);
        Animal unknownAnimal = new Animal("Test", "Dragon", 100, false);

        // Animal identique (pour le test de recherche et d'unicité)
        Animal lionCopy = new Animal("Felidae", "Lion", 8, true);

        // Création du Zoo avec une petite capacité (pour tester la saturation)
        // Instruction 14 : La capacité est fixée à la création
        Zoo myZoo = new Zoo("Mon Zoo", "Tunis", 2);

        // Autre Zoo pour la comparaison (Instruction 16)
        Zoo smallZoo = new Zoo("Small Zoo", "Sfax", 5);
        smallZoo.addAnimal(elephant);


        System.out.println("=== Instruction 10 & 12 : Test addAnimal() ===");

        // Ajout réussi
        System.out.println("Ajout Lion: " + myZoo.addAnimal(lion)); // true
        System.out.println("Ajout Elephant: " + myZoo.addAnimal(elephant)); // true

        // Test de dépassement de la capacité (Zoo plein) [cite: 6]
        System.out.println("Ajout Tiger (Zoo plein): " + myZoo.addAnimal(tiger)); // false (car capacité = 2)

        // Test d'unicité (Lion déjà présent) [cite: 15]
        System.out.println("Ajout LionCopy (déjà présent): " + myZoo.addAnimal(lionCopy)); // false

        myZoo.displayAnimals();


        System.out.println("\n=== Instruction 11 : Test searchAnimal() ===");

        // Test de recherche réussie (Lion existe)
        int indexLion = myZoo.searchAnimal(lion);
        System.out.println("Recherche Lion (Original): " + indexLion); // 0 ou 1

        // Test de recherche échouée (Dragon n'existe pas)
        int indexDragon = myZoo.searchAnimal(unknownAnimal);
        System.out.println("Recherche Dragon: " + indexDragon); // -1

        // Test avec un nouvel objet ayant le même nom (Instruction 11, deuxième partie)
        // Le résultat sera l'indice du Lion existant, car la recherche se fait sur le nom [cite: 12]
        int indexLionCopy = myZoo.searchAnimal(lionCopy);
        System.out.println("Recherche LionCopy (même nom): " + indexLionCopy); // 0 ou 1
        // Remarque : Le résultat est le même car la méthode cherche uniquement le nom [cite: 12]


        System.out.println("\n=== Instruction 13 : Test removeAnimal() ===");
        // Suppression réussie
        System.out.println("Suppression Lion: " + myZoo.removeAnimal(lion)); // true

        // Suppression échouée (Dragon n'existe pas)
        System.out.println("Suppression Dragon: " + myZoo.removeAnimal(unknownAnimal)); // false

        // Vérification après suppression (reste Elephant)
        myZoo.displayAnimals();


        System.out.println("\n=== Instruction 15 : Test isZooFull() ===");
        // Après suppression du Lion, il reste 1 animal pour 2 cages
        System.out.println("Zoo plein après suppression? " + myZoo.isZooFull()); // false

        // Ajout d'un autre animal pour remplir
        myZoo.addAnimal(tiger);

        // Après ajout, 2 animaux pour 2 cages
        System.out.println("Zoo plein après nouvel ajout? " + myZoo.isZooFull()); // true


        System.out.println("\n=== Instruction 16 : Test comparerZoo() ===");
        System.out.println("myZoo: " + myZoo.animalCount + " animaux.");
        System.out.println("smallZoo: " + smallZoo.animalCount + " animaux.");

        Zoo plusGrand = Zoo.comparerZoo(myZoo, smallZoo); // [cite: 26]
        System.out.println("Le zoo avec le plus d'animaux est: " + plusGrand.name);
        // myZoo a 2 animaux, smallZoo en a 1. Résultat: myZoo
    }
}