public class Main {
    public static void main(String[] args) {

        // 1. Création d'objets Animal en utilisant le constructeur paramétré (Instruction 7)
        Animal lion = new Animal("Felis", "Simba", 5, true);
        Animal penguin = new Animal("Spheniscidae", "Ping", 2, false);

        // 2. Création de l'objet Zoo en utilisant le constructeur paramétré (Instruction 7)
        Zoo myZoo = new Zoo("Animal Kingdom", "Marrakech", 10);

        // Ajout des animaux au zoo
        myZoo.addAnimal(lion);
        myZoo.addAnimal(penguin);

        // 3. Affichage avec la méthode displayZoo() (Instruction 8)
        System.out.println("--- Affichage via displayZoo() ---");
        myZoo.displayZoo();

        // 4. Affichage direct grâce à toString() (Instruction 9)
        System.out.println("--- Affichage direct (toString()) ---");
        System.out.println("Zoo: " + myZoo);
        System.out.println("Lion: " + lion);
        System.out.println("Pingouin: " + penguin.toString());
    }
}