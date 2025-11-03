package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== INSTRUCTION 33 : TEST ZOO FULL EXCEPTION ===");

        // Instruction 33 : Zoo avec seulement 3 cages
        Zoo petitZoo = new Zoo("Petit Zoo", "Tunis", 3);

        try {
            // Création et ajout d'animaux
            Animal lion = new Animal("Félidé", "Lion", 5, true);
            Animal elephant = new Animal("Éléphantidé", "Éléphant", 10, true);
            Animal tigre = new Animal("Félidé", "Tigre", 3, true);
            Animal girafe = new Animal("Giraffidé", "Girafe", 7, true); // Doit causer une exception

            petitZoo.addAnimal(lion);
            System.out.println("Nombre d'animaux après ajout lion: " + petitZoo.getAnimalCount());

            petitZoo.addAnimal(elephant);
            System.out.println("Nombre d'animaux après ajout éléphant: " + petitZoo.getAnimalCount());

            petitZoo.addAnimal(tigre);
            System.out.println("Nombre d'animaux après ajout tigre: " + petitZoo.getAnimalCount());

            // Cette ligne doit lever ZooFullException
            petitZoo.addAnimal(girafe);
            System.out.println("Nombre d'animaux après ajout girafe: " + petitZoo.getAnimalCount());

        } catch (ZooFullException e) {
            System.out.println("Exception attrapée: " + e.getMessage());
            System.out.println("Nombre d'animaux final: " + petitZoo.getAnimalCount());
        } catch (InvalidAgeException e) {
            System.out.println("Exception d'âge invalide: " + e.getMessage());
        }

        System.out.println("\n=== INSTRUCTION 34 : TEST INVALID AGE EXCEPTION ===");

        try {
            // Test avec âge négatif - doit lever InvalidAgeException
            Animal animalAgeNegatif = new Animal("Test", "Animal Test", -5, true);
            petitZoo.addAnimal(animalAgeNegatif);

        } catch (InvalidAgeException e) {
            System.out.println("Exception d'âge invalide attrapée: " + e.getMessage());
        } catch (ZooFullException e) {
            System.out.println("Exception zoo plein: " + e.getMessage());
        }

        System.out.println("\n=== TEST COMPLET AVEC MULTIPLES EXCEPTIONS ===");

        try {
            // Test avec animaux aquatiques et exceptions
            Dolphin dolphin = new Dolphin("Delphinidé", "Dauphin", 8, true, "Océan", 35.5f);
            Penguin penguin = new Penguin("Sphéniscidé", "Pingouin", 3, true, "Antarctique", 50.0f);

            // Test d'âge invalide pour un pingouin
            Penguin penguinAgeInvalide = new Penguin("Sphéniscidé", "Pingouin Invalide", -2, true, "Arctique", 30.0f);

        } catch (InvalidAgeException e) {
            System.out.println("Exception lors de la création d'animal: " + e.getMessage());
        }

        System.out.println("\n=== TEST AVEC BLOOC FINALLY ===");

        Zoo testZoo = new Zoo("Zoo Test", "Test Ville", 2);

        try {
            Animal a1 = new Animal("Famille1", "Animal1", 2, true);
            Animal a2 = new Animal("Famille2", "Animal2", 3, false);
            Animal a3 = new Animal("Famille3", "Animal3", 1, true); // Doit causer exception

            testZoo.addAnimal(a1);
            testZoo.addAnimal(a2);
            testZoo.addAnimal(a3); // ZooFullException

        } catch (ZooFullException e) {
            System.out.println("Zoo plein exception: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("Âge invalide exception: " + e.getMessage());
        } finally {
            System.out.println("Bloc finally exécuté - Nombre d'animaux: " + testZoo.getAnimalCount());
            testZoo.displayAnimals();
        }

        System.out.println("\n=== TEST HIÉRARCHIE D'EXCEPTIONS ===");

        try {
            // Test avec plusieurs types d'erreurs
            Animal animalValide = new Animal("Canidé", "Chien", 3, true);
            Animal animalAgeInvalide = new Animal("Félidé", "Chat", -1, true);

            testZoo.addAnimal(animalValide);
            testZoo.addAnimal(animalAgeInvalide); // InvalidAgeException

        } catch (Exception e) {
            System.out.println("Exception générale attrapée: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        System.out.println("\n=== PROGRAMME TERMINÉ AVEC SUCCÈS ===");
    }
}