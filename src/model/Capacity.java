package model;
import model.exceptions.InvalidTiltException;
import service.*;

import java.util.Objects;

public class Capacity {
    private int cap; //вместимость
    private int rem; //остаток

    public Capacity(String cap, PositiveIntReader reader){
        int value = reader.read(cap).intValue();
        this.cap = value;
        this.rem = value;
    }

    public int getCap(){return cap;}
    public int getRem(){return rem;}

    public int calculatePour(int angle, int requestedMl){
        if (angle < 1 || angle > 180){
            throw new InvalidTiltException("Угол должен быть от 1 до 180 градусов");
        }
        if (requestedMl <=0 ) {
            throw new IllegalArgumentException("Запрошенный объём должен быть положительным");
        }
        int amount = requestedMl * angle/180;

        double coefficient = 0.9 + Math.random()*0.2;
        amount = (int) (amount * coefficient);

        if (amount < 1){amount = 1;}
        if (amount > requestedMl){amount = requestedMl;}
        if (amount > rem){amount = rem;}

        return amount;
    }

    public void reduce(int amountMl){
        if (amountMl <= 0 || amountMl > rem) {
            throw new IllegalArgumentException("Нельзя уменьшить остаток воды на такое количество");
        }
        rem -= amountMl;
    }

    @Override public boolean equals(Object object){
        if (this==object){return true;}
        if (object == null || this.getClass() != object.getClass()){
            return false;
        }
        Capacity capacity = (Capacity) object;
        return this.cap == capacity.cap && this.rem == capacity.rem;
    }

    @Override public int hashCode(){
        return Objects.hash(cap, rem);
    }

    @Override public String toString() {
        return "Capacity: cap = " + cap + ", rem = " + rem;
    }
}
