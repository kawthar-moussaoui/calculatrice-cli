package dz.univ.calculatrice;

import java.util.Scanner;

/** Point d'entrée de la calculatrice. */
public final class Main {

    private Main() {
        // Classe utilitaire.
    }

    /**
     * Méthode principale.
     * @param args arguments de lancement
     */
    public static void main(final String[] args) {
        final Scanner scanner = new Scanner(System.in);

        System.out.println("=== Calculatrice ===");
        System.out.println("1. Addition (+)");
        System.out.println("2. Soustraction (-)");
        System.out.print("Votre choix : ");

        final int choice = scanner.nextInt();

        System.out.print("Premier nombre : ");
        final double first = scanner.nextDouble();

        System.out.print("Deuxième nombre : ");
        final double second = scanner.nextDouble();

        final Operation operation;

        if (choice == 1) {
            operation = new AddOperation();
        } else if (choice == 2) {
            operation = new SubtractOperation();
        } else {
            System.out.println("Choix invalide !");
            scanner.close();
            return;
        }

        final double result = operation.execute(first, second);

        System.out.println("Résultat : " + result);

        scanner.close();
    }
}