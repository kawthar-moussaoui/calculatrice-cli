package dz.univ.calculatrice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Tests de la classe AddOperation. */
class AddOperationTest {

    @Test
    void testAddition() {
        final AddOperation addition = new AddOperation();

        assertEquals(5.0, addition.execute(2.0, 3.0));
    }

    @Test
    void testSymbol() {
        final AddOperation addition = new AddOperation();

        assertEquals("+", addition.symbol());
    }
}