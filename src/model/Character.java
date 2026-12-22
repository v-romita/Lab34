package model;
import model.enums.Mood;
import service.*;
import model.records.*;
import java.util.ArrayList;
import java.util.Objects;

public abstract class Character implements DrinkReceiver{
    private String name;
    private Mood mood;
    private int thirst;

    protected Character(String name, String thirst, PositiveIntReader reader){
        if (name==null || name.isEmpty()){
            throw new IllegalArgumentException("Имя персонажа не задано");
        }
        this.name=name;
        this.thirst = reader.read(thirst);
        this.mood = Mood.NEUTRAL;
    }

    public String getName(){
        return name;
    }
    public Mood getMood(){
        return mood;
    }
    public int getThirst(){
        return thirst;
    }

    protected void setMood(Mood mood){
        if (mood == null){
            throw new IllegalArgumentException("Настроение не задано");
        }
        this.mood = mood;
    }

    public void reduceThirst(int amountMl){
        if (amountMl<=0){
            throw new IllegalArgumentException("Количество выпитой воды должно быть больше нуля");
        }
        thirst-=amountMl;
        if (thirst<=0){
            thirst=0;
            mood = Mood.SATISFIED;
        }
        else{
            mood = Mood.THIRSTY;
        }
    }

    public abstract void reactToDrink(int amountMl);

    public TripCalculation calculateTrips(Cane cane, Bottle bottle){
        if (cane == null || bottle ==null){
            throw new IllegalArgumentException("Не заданы трость или бутылка");
        }
        int trips = (int) Math.ceil(cane.cost()/bottle.getPrice());
        return new TripCalculation(cane.cost(), bottle.getPrice(), trips);
    }

    public ArrayList<TrainTrip> createTrips(TripCalculation calculation, String purpose){
        if (calculation==null || purpose==null) {
            throw new IllegalArgumentException("Не заданы расчет или цель поездки");
        }
        ArrayList<TrainTrip> trips = new ArrayList<>();
        for (int i=1; i<=calculation.trips(); i++){
            trips.add(new TrainTrip(i,purpose));
        }
        return trips;
    }

    @Override public boolean equals(Object object){
        if (this==object){return true;}
        if (object == null || this.getClass() != object.getClass()){
            return false;
        }
        Character character = (Character) object;
        return this.thirst == character.thirst && this.mood == character.mood && Objects.equals(this.name, character.name);
    }

    @Override public int hashCode(){
        return Objects.hash(name, mood, thirst);
    }

    @Override public String toString(){
        return "Character: name = "+name+", mood = "+mood+", thirst = "+thirst;
    }
}
