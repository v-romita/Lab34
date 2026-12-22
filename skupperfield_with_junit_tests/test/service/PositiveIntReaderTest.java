package service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositiveIntReaderTest {
    private final PositiveIntReader reader = new PositiveIntReader();

    @Test
    void readsPositiveInteger() {
        assertEquals(25, reader.read("25"));
    }

    @Test
    void rejectsZeroAndNegativeNumbers() {
        assertThrows(IllegalArgumentException.class, () -> reader.read("0"));
        assertThrows(IllegalArgumentException.class, () -> reader.read("-7"));
    }

    @Test
    void rejectsNonIntegerText() {
        assertThrows(IllegalArgumentException.class, () -> reader.read("2.5"));
        assertThrows(IllegalArgumentException.class, () -> reader.read("abc"));
    }
}
