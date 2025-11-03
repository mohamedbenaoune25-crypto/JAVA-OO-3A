package tn.esprit.gestionzoo.entities;

public class InvalidAgeException extends Exception {
    public InvalidAgeException() {
        super("L'âge de l'animal ne peut pas être négatif!");
    }

    public InvalidAgeException(String message) {
        super(message);
    }

    public InvalidAgeException(int age) {
        super("L'âge " + age + " est invalide! L'âge ne peut pas être négatif.");
    }
}