package dz.univ.calculatrice;

/** Interface représentant une opération mathématique. */
public interface Operation {

    double execute(double first, double second);

    String symbol();
}