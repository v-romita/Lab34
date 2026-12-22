package model;

import service.PositiveIntReader;
import model.enums.*;

import java.util.Objects;

public class Skupperfield extends Character{
    private double caneExpense;
    private double perceivedLoss;
    private int totalDrunkMl;

    public Skupperfield(String name, String thirst, double caneExpense, PositiveIntReader reader){
        super(name, thirst, reader);

        if (caneExpense <= 0){
            throw new IllegalArgumentException("Стоимость трости должна быть положительной");
        }
        this.caneExpense = caneExpense;
        this.perceivedLoss = caneExpense;
        this.totalDrunkMl = 0;
    }

    @Override public void reactToDrink(int amountMl){
        if (amountMl<=0){
            throw new IllegalArgumentException("Количество выпитой воды должно быть больше нуля");
        }

        totalDrunkMl += amountMl;
        reduceThirst(amountMl);
    }

    public void accountForBottle(double bottleCost){
        if (bottleCost<=0){
            throw new IllegalArgumentException("Стоимость бутылки должна быть положительной");
        }
        perceivedLoss = perceivedLoss - bottleCost;
        if (perceivedLoss < 0) {
            perceivedLoss = 0;
        }

        System.out.println("С удовольствием глотая эту сладкую, пахучую, приятно щиплющую за язык жидкость, " + getName() + " прикидывал в уме, во сколько обошлась бы ему газированная вода, если бы понадобилось уплатить за нее.");
        System.out.println("Эту сумму он вычитал из суммы, затраченной на покупку трости, и испытывал удовольствие оттого, что сумма пропажи как бы становилась меньше. ");
    }

    public void beginDreaming(){
        setMood(Mood.DREAMING);
        System.out.println("В соответствии с этим текли и мысли в голове "+getName()+ ".");
        System.out.println("Постепенно увлекшись, "+ getName() +" стал мечтать о том, как было бы хорошо, если бы при каждой железнодорожной поездке ему удавалось выпить хотя бы бутылку бесплатно. ");
    }
    public void becomeHappy(){
        setMood(Mood.HAPPY);
        System.out.println(getName()+ " постепенно забыл о своих огорчениях и пришел в хорошее настроение.");
    }

    public int getTotalDrunkMl(){
        return totalDrunkMl;
    }
    public double getPerceivedLoss(){
        return perceivedLoss;
    }
    public double getCaneExpense(){
        return caneExpense;
    }




    @Override public boolean equals(Object object){
        if (!super.equals(object)){
            return false;
        }
        Skupperfield skupperfield = (Skupperfield) object;
        return Double.compare(this.caneExpense, skupperfield.caneExpense)==0 && Double.compare(this.perceivedLoss, skupperfield.perceivedLoss)==0 && this.totalDrunkMl==skupperfield.totalDrunkMl;
    }

    @Override public int hashCode(){
        return Objects.hash(super.hashCode(), caneExpense, perceivedLoss, totalDrunkMl);
    }

    @Override public String toString(){
        return "Skupperfield: name = "+getName()+", mood = "+getMood()+", thirst = "+getThirst()+", caneExpense = "+ caneExpense+", perceivedLoss = "+ perceivedLoss+", totalDrunkMl = "+ totalDrunkMl;
    }
}
