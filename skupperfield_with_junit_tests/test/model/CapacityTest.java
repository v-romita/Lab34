package model;

import org.junit.jupiter.api.Test;
import service.PositiveIntReader;
import static org.junit.jupiter.api.Assertions.*;

class CapacityTest {
    private final PositiveIntReader reader = new PositiveIntReader();

    @Test
    void constructorSetsCapacityAndRemainingAmount() {
        Capacity capacity = new Capacity("500", reader);

        assertEquals(500, capacity.getCap());
        assertEquals(500, capacity.getRem());
    }

    @Test
    void reduceDecreasesRemainingAmount() {
        Capacity capacity = new Capacity("500", reader);

        capacity.reduce(125);

        assertEquals(375, capacity.getRem());
        assertEquals(500, capacity.getCap());
    }

    @Test
    void reduceRejectsInvalidAmount() {
        Capacity capacity = new Capacity("100", reader);

        assertThrows(IllegalArgumentException.class, () -> capacity.reduce(0));
        assertThrows(IllegalArgumentException.class, () -> capacity.reduce(-1));
        assertThrows(IllegalArgumentException.class, () -> capacity.reduce(101));
        assertEquals(100, capacity.getRem());
    }

    @Test
    void calculatePourReturnsAmountWithinExpectedBounds() {
        Capacity capacity = new Capacity("1000", reader);

        int amount = capacity.calculatePour(90, 100);

        // Из-за случайного коэффициента точное значение заранее неизвестно.
        assertTrue(amount >= 45 && amount <= 55);
        assertTrue(amount <= capacity.getRem());
        assertEquals(1000, capacity.getRem()); // calculatePour сам не меняет остаток.
    }

    @Test
    void calculatePourRejectsInvalidArguments() {
        Capacity capacity = new Capacity("100", reader);

        assertThrows(RuntimeException.class, () -> capacity.calculatePour(0, 50));
        assertThrows(RuntimeException.class, () -> capacity.calculatePour(181, 50));
        assertThrows(IllegalArgumentException.class, () -> capacity.calculatePour(90, 0));
    }
}
