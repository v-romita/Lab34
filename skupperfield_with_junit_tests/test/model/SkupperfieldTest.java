package model;

import org.junit.jupiter.api.Test;
import model.enums.Mood;
import service.PositiveIntReader;
import static org.junit.jupiter.api.Assertions.*;

class SkupperfieldTest {
    private final PositiveIntReader reader = new PositiveIntReader();

    @Test
    void startsWithNeutralMoodAndSpecifiedThirst() {
        Skupperfield character = new Skupperfield("Скуперфильд", "100", 200, reader);

        assertEquals("Скуперфильд", character.getName());
        assertEquals(100, character.getThirst());
        assertEquals(Mood.NEUTRAL, character.getMood());
        assertEquals(0, character.getTotalDrunkMl());
    }

    @Test
    void drinkingReducesThirstAndIncreasesTotalDrunkAmount() {
        Skupperfield character = new Skupperfield("Скуперфильд", "100", 200, reader);

        character.reactToDrink(30);

        assertEquals(70, character.getThirst());
        assertEquals(30, character.getTotalDrunkMl());
        assertEquals(Mood.THIRSTY, character.getMood());
    }

    @Test
    void drinkingMoreThanThirstSetsThirstToZeroAndMoodToSatisfied() {
        Skupperfield character = new Skupperfield("Скуперфильд", "40", 200, reader);

        character.reactToDrink(60);

        assertEquals(0, character.getThirst());
        assertEquals(60, character.getTotalDrunkMl());
        assertEquals(Mood.SATISFIED, character.getMood());
    }

    @Test
    void rejectsNonPositiveDrinkAmount() {
        Skupperfield character = new Skupperfield("Скуперфильд", "100", 200, reader);

        assertThrows(IllegalArgumentException.class, () -> character.reactToDrink(0));
        assertThrows(IllegalArgumentException.class, () -> character.reactToDrink(-5));
        assertEquals(0, character.getTotalDrunkMl());
        assertEquals(100, character.getThirst());
    }

    @Test
    void accountsForBottlePriceWithoutGoingBelowZero() {
        Skupperfield character = new Skupperfield("Скуперфильд", "100", 200, reader);

        character.accountForBottle(50);
        assertEquals(150.0, character.getPerceivedLoss(), 0.000001);

        character.accountForBottle(500);
        assertEquals(0.0, character.getPerceivedLoss(), 0.000001);
    }

    @Test
    void changesMoodForDreamingAndHappiness() {
        Skupperfield character = new Skupperfield("Скуперфильд", "100", 200, reader);

        character.beginDreaming();
        assertEquals(Mood.DREAMING, character.getMood());

        character.becomeHappy();
        assertEquals(Mood.HAPPY, character.getMood());
    }
}
