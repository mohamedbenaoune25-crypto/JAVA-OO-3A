public class ZooManagement {
    // 2. Déclaration des variables membres avec initialisation
    // int nbrCages (initialisée à 20) [cite: 17, 18]
    // String zooName (initialisée à "my zoo") [cite: 17, 19]
    private static final int INITIAL_CAGES = 20;
    private static final String INITIAL_NAME = "my zoo";

    public static void main(String[] args) {
        // 3. Afficher un message combinant ces deux informations: [cite: 20]
        // "my zoo comporte 20 cages" [cite: 22]
        System.out.println(INITIAL_NAME + " comporte " + INITIAL_CAGES + " cages");
    }
}