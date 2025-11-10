package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== INSTRUCTION 38 : TEST DES INTERFACES ET ENUM ===");

        try {
            // Instruction 38 : Création d'objets pour tester les interfaces

            System.out.println("\n1. TEST DES ANIMAUX AQUATIQUES (CARNIVORES)");

            // Création d'animaux aquatiques
            Aquatic aquaticGeneral = new Aquatic("Poisson", "Requin", 5, false, "Océan") {
                @Override
                public void swim() {
                    System.out.println(getName() + " nage dans l'océan");
                }
            };

            Dolphin dolphin = new Dolphin("Delphinidé", "Flipper", 8, true, "Océan Atlantique", 35.5f);
            Penguin penguin = new Penguin("Sphéniscidé", "Pingou", 3, true, "Antarctique", 50.0f);

            // Test des méthodes Carnivore pour les animaux aquatiques
            System.out.println("\n--- Test Carnivore sur Aquatic général ---");
            aquaticGeneral.eatMeat(Food.MEAT);
            aquaticGeneral.eatMeat(Food.PLANT);
            aquaticGeneral.eatMeat(Food.BOTH);

            System.out.println("\n--- Test Carnivore sur Dauphin ---");
            dolphin.eatMeat(Food.MEAT);
            dolphin.eatMeat(Food.PLANT);

            System.out.println("\n--- Test Carnivore sur Pingouin ---");
            penguin.eatMeat(Food.MEAT);
            penguin.eatMeat(Food.BOTH);

            System.out.println("\n2. TEST DES ANIMAUX TERRESTRES (OMNIVORES)");

            // Création d'animaux terrestres
            Terrestrial lion = new Terrestrial("Félidé", "Lion", 5, true, 4);
            Terrestrial elephant = new Terrestrial("Éléphantidé", "Éléphant", 10, true, 4);
            Terrestrial ours = new Terrestrial("Ursidé", "Ours", 7, true, 4);

            // Test des méthodes Omnivore pour les animaux terrestres
            System.out.println("\n--- Test Omnivore sur Lion ---");
            lion.eatMeat(Food.MEAT);
            lion.eatPlant(Food.PLANT);
            lion.eatPlantAndMeat(Food.BOTH);

            System.out.println("\n--- Test Omnivore sur Éléphant ---");
            elephant.eatMeat(Food.MEAT);
            elephant.eatPlant(Food.PLANT);
            elephant.eatPlantAndMeat(Food.BOTH);

            System.out.println("\n--- Test Omnivore sur Ours ---");
            ours.eatMeat(Food.MEAT);
            ours.eatPlant(Food.PLANT);
            ours.eatPlantAndMeat(Food.BOTH);
            ours.eatPlantAndMeat(Food.MEAT);

            System.out.println("\n3. TEST DE POLYMORPHISME AVEC INTERFACES");

            // Polymorphisme avec interface Carnivore
            System.out.println("\n--- Polymorphisme Carnivore ---");
            Carnivore<Food>[] carnivores = new Carnivore[] { dolphin, penguin, aquaticGeneral, lion };

            for (Carnivore<Food> carnivore : carnivores) {
                carnivore.eatMeat(Food.MEAT);
            }

            // Polymorphisme avec interface Omnivore
            System.out.println("\n--- Polymorphisme Omnivore ---");
            Omnivore<Food>[] omnivores = new Omnivore[] { lion, elephant, ours };

            for (Omnivore<Food> omnivore : omnivores) {
                if (omnivore instanceof Animal) {
                    Animal animal = (Animal) omnivore;
                    System.out.println("Test pour " + animal.getName() + ":");
                }
                omnivore.eatMeat(Food.MEAT);
                omnivore.eatPlant(Food.PLANT);
                omnivore.eatPlantAndMeat(Food.BOTH);
                System.out.println("---");
            }

            System.out.println("\n4. TEST DES MÉTHODES SPÉCIFIQUES");

            // Test des méthodes spécifiques avec nage
            System.out.println("\n--- Méthodes spécifiques ---");
            dolphin.swim();
            penguin.swim();

            // Test avec différents types de nourriture
            System.out.println("\n--- Test avec différents types de nourriture ---");
            for (Food food : Food.values()) {
                System.out.println("\nNourriture: " + food);
                System.out.print("Dauphin: ");
                dolphin.eatMeat(food);
                System.out.print("Lion: ");
                lion.eatPlantAndMeat(food);
            }

            System.out.println("\n5. TEST D'INTÉGRATION AVEC LE ZOO");

            // Intégration avec le zoo
            Zoo zoo = new Zoo("Zoo des Interfaces", "Tunis", 10);

            // Ajout des animaux au zoo
            zoo.addAnimal(lion);
            zoo.addAnimal(elephant);
            zoo.addAnimal(ours);

            // Ajout des animaux aquatiques
            zoo.addAquaticAnimal(dolphin);
            zoo.addAquaticAnimal(penguin);

            System.out.println("\n--- Affichage du zoo ---");
            zoo.displayAnimals();
            zoo.displayAquaticAnimals();

        } catch (InvalidAgeException e) {
            System.out.println("Exception d'âge invalide: " + e.getMessage());
        } catch (ZooFullException e) {
            System.out.println("Exception zoo plein: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Exception générale: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("\n=== PROGRAMME TERMINÉ AVEC SUCCÈS ===");
    }
}