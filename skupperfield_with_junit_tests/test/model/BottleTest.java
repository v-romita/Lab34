package model;

import org.junit.jupiter.api.Test;
import model.enums.BottleState;
import model.exceptions.BottleEmptyException;
import service.PositiveDoubleReader;
import service.PositiveIntReader;
import static org.junit.jupiter.api.Assertions.*;

class BottleTest {
    private final PositiveDoubleReader doubleReader = new PositiveDoubleReader();
    private final PositiveIntReader intReader = new PositiveIntReader();

    @Test
    void startsUprightAndCanBeTilted() {
        Bottle bottle = new Bottle("Бутылка", "20", doubleReader);

        assertEquals(BottleState.UPRIGH, bottle.getState());
        assertEquals(0, bottle.getTiltAngle());

        bottle.tiltTo(90);

        assertEquals(BottleState.TILTED, bottle.getState());
        assertEquals(90, bottle.getTiltAngle());
    }

    @Test
    void rejectsTiltOutsideAllowedRange() {
        Bottle bottle = new Bottle("Бутылка", "20", doubleReader);

        assertThrows(RuntimeException.class, () -> bottle.tiltTo(0));
        assertThrows(RuntimeException.class, () -> bottle.tiltTo(181));
    }

    @Test
    void pouringTransfersWaterAndUpdatesBothObjects() throws BottleEmptyException {
        Bottle bottle = new Bottle("Бутылка", "20", doubleReader);
        Capacity capacity = new Capacity("500", intReader);
        Skupperfield receiver = new Skupperfield("Скуперфильд", "500", 200, intReader);
        bottle.tiltTo(180);

        int poured = bottle.pourInto(receiver, capacity, 100);

        assertTrue(poured >= 90 && poured <= 100);
        assertEquals(500 - poured, capacity.getRem());
        assertEquals(poured, receiver.getTotalDrunkMl());
        assertEquals(500 - poured, receiver.getThirst());
        assertEquals(BottleState.TILTED, bottle.getState());
    }

    @Test
    void emptyCapacityCausesBottleEmptyExceptionAndEmptyState() {
        Bottle bottle = new Bottle("Бутылка", "20", doubleReader);
        Capacity capacity = new Capacity("100", intReader);
        capacity.reduce(100);
        Skupperfield receiver = new Skupperfield("Скуперфильд", "100", 200, intReader);
        bottle.tiltTo(90);

        assertThrows(BottleEmptyException.class, () -> bottle.pourInto(receiver, capacity, 20));
        assertEquals(BottleState.EMPTY, bottle.getState());
        assertEquals(0, receiver.getTotalDrunkMl());
    }

    @Test
    void overturnAndFallChangeBottleState() {
        Bottle bottle = new Bottle("Бутылка", "20", doubleReader);

        bottle.overturn();
        assertEquals(BottleState.OVERTURNED, bottle.getState());

        bottle.fall();
        assertEquals(BottleState.FALLEN, bottle.getState());
    }
}
