package dz.univ.calculatrice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Tests de la classe SubtractOperation. */
class SubtractOperationTest {

    @Test
    void testSoustraction() {
        final SubtractOperation soustraction = new SubtractOperation();

        assertEquals(2.0, soustraction.execute(5.0, 3.0));
    }

    @Test
    void testSymbol() {
        final SubtractOperation soustraction = new SubtractOperation();

        assertEquals("-", soustraction.symbol());
    }
}