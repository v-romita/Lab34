package model;
import model.enums.*;
import service.*;
import model.exceptions.*;

import java.util.Objects;

public class Bottle {
    private String name;
    private double price;
    private int tiltAngle;
    private BottleState state;

    public Bottle(String name, String price, PositiveDoubleReader reader){
        if (name == null || name.isEmpty()){
            throw new IllegalArgumentException("Имя бутылки не задано");
        }
        this.name=name;
        this.price = reader.read(price).doubleValue();
        this.state = BottleState.UPRIGH;
        this.tiltAngle = 0;
    }

    public double getPrice(){ return price;}
    public BottleState getState(){return state;}
    public int getTiltAngle(){return tiltAngle;}
    public String getName(){ return name;}

    public void tiltTo(int angle) throws InvalidTiltException {
        if (angle < 1 || angle > 180) {
            throw new InvalidTiltException("Угол должен быть от 1 до 180 градусов");
        }
        tiltAngle = angle;
        state = BottleState.TILTED;

    }

    public int pourInto(DrinkReceiver receiver, Capacity capacity, int requestedMl) throws BottleEmptyException{
        if (receiver == null || capacity == null) {
            throw new IllegalArgumentException("Не заданы получатель или вместимость");
        }
        if (requestedMl<=0){
            throw new IllegalArgumentException("Запрошенный объём должен быть положительным");
        }
        if (capacity.getRem() == 0){
            state = BottleState.EMPTY;
            throw new BottleEmptyException("В бутылке закончилась вода");
        }
        if (tiltAngle == 0){
            throw new IllegalArgumentException("Не задан угол наклона бутылки");
        }

        state = BottleState.POURING;
        int amount = capacity.calculatePour(tiltAngle, requestedMl);
        System.out.println(getName() + " наклонялась больше, благодаря чему газированная вода текла не переставая. ");

        if (amount <=0){
            state = BottleState.EMPTY;
            throw new BottleEmptyException("В бутылке закончилась вода, она пуста");
        }
        capacity.reduce(amount);
        receiver.reactToDrink(amount);

        if (capacity.getRem() == 0) {
            state = BottleState.EMPTY;
        } else {
            state = BottleState.TILTED;
        }

        return amount;
    }

    public void overturn(){
        state = BottleState.OVERTURNED;
        System.out.println("Как раз в этот момент " + getName() + " окончательно опрокинулась.");
    }
    public void fall(){
        state = BottleState.FALLEN;
        System.out.println("Полетев вниз, стукнула по лбу.");
    }

    @Override public boolean equals(Object object){
        if (this==object){return true;}
        if (object == null || this.getClass() != object.getClass()){
            return false;
        }
        Bottle bottle = (Bottle) object;
        return Double.compare(this.price, bottle.price) == 0 && tiltAngle == bottle.tiltAngle && Objects.equals(name, bottle.name) && state == bottle.state;
    }

    @Override public int hashCode(){
        return Objects.hash(name, price, tiltAngle, state);
    }

    @Override public String toString() {
        return "Bottle: name = " + name + ", price = " + price + ", tiltAngle = " + tiltAngle + ", state = " + state;
    }
}
