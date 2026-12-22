package model;

import org.junit.jupiter.api.Test;
import service.PositiveDoubleReader;
import service.PositiveIntReader;
import static org.junit.jupiter.api.Assertions.*;

class EqualityTest {
    @Test
    void equalObjectsHaveEqualHashCodes() {
        PositiveIntReader intReader = new PositiveIntReader();
        PositiveDoubleReader doubleReader = new PositiveDoubleReader();

        Skupperfield first = new Skupperfield("Скуперфильд", "100", 200, intReader);
        Skupperfield second = new Skupperfield("Скуперфильд", "100", 200, intReader);
        Bottle firstBottle = new Bottle("Бутылка", "20", doubleReader);
        Bottle secondBottle = new Bottle("Бутылка", "20", doubleReader);
        Capacity firstCapacity = new Capacity("500", intReader);
        Capacity secondCapacity = new Capacity("500", intReader);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());

        assertEquals(firstBottle, secondBottle);
        assertEquals(firstBottle.hashCode(), secondBottle.hashCode());

        assertEquals(firstCapacity, secondCapacity);
        assertEquals(firstCapacity.hashCode(), secondCapacity.hashCode());
    }
}
