package model;

import org.junit.jupiter.api.Test;
import model.records.Cane;
import model.records.TrainTrip;
import model.records.TripCalculation;
import service.PositiveDoubleReader;
import service.PositiveIntReader;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class CharacterTripsTest {
    private final PositiveIntReader intReader = new PositiveIntReader();
    private final PositiveDoubleReader doubleReader = new PositiveDoubleReader();

    @Test
    void calculatesWholeNumberOfTripsByRoundingUp() {
        Skupperfield character = new Skupperfield("Скуперфильд", "100", 200, intReader);
        Cane cane = new Cane("Трость", 105.0, true);
        Bottle bottle = new Bottle("Бутылка", "20", doubleReader);

        TripCalculation result = character.calculateTrips(cane, bottle);

        assertEquals(105.0, result.caneCost(), 0.000001);
        assertEquals(20.0, result.bottleCost(), 0.000001);
        assertEquals(6, result.trips());
    }

    @Test
    void createsNumberedTripsWithGivenPurpose() {
        Skupperfield character = new Skupperfield("Скуперфильд", "100", 200, intReader);
        TripCalculation calculation = new TripCalculation(100, 25, 4);

        ArrayList<TrainTrip> trips = character.createTrips(calculation, "Возмещение");

        assertEquals(4, trips.size());
        for (int i = 0; i < trips.size(); i++) {
            assertEquals(i + 1, trips.get(i).number());
            assertEquals("Возмещение", trips.get(i).purpose());
        }
    }

    @Test
    void rejectsMissingCalculationOrPurpose() {
        Skupperfield character = new Skupperfield("Скуперфильд", "100", 200, intReader);

        assertThrows(IllegalArgumentException.class, () -> character.createTrips(null, "Цель"));
        assertThrows(IllegalArgumentException.class,
                () -> character.createTrips(new TripCalculation(100, 25, 4), null));
    }
}
