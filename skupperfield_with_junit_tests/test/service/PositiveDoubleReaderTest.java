package service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositiveDoubleReaderTest {
    private final PositiveDoubleReader reader = new PositiveDoubleReader();

    @Test
    void readsPositiveDecimal() {
        assertEquals(12.5, reader.read("12.5").doubleValue(), 0.000001);
    }

    @Test
    void rejectsNonPositiveAndNonFiniteValues() {
        assertThrows(IllegalArgumentException.class, () -> reader.read("0"));
        assertThrows(IllegalArgumentException.class, () -> reader.read("-1.5"));
        assertThrows(IllegalArgumentException.class, () -> reader.read("NaN"));
        assertThrows(IllegalArgumentException.class, () -> reader.read("Infinity"));
    }

    @Test
    void rejectsTextThatIsNotANumber() {
        assertThrows(IllegalArgumentException.class, () -> reader.read("hello"));
    }
}
