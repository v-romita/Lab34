package app;


import model.Bottle;
import model.Capacity;
import model.Skupperfield;
import model.exceptions.*;
import model.records.*;
import service.*;

import java.util.ArrayList;


public class Main {
    public static void main(String[] args){
        if (args.length >5) {
            System.out.println("Можно передать не более пяти аргументов");
            printUsage();
            return;
        }

        PositiveDoubleReader doubleReader = new PositiveDoubleReader();
        PositiveIntReader intReader = new PositiveIntReader();

        String caneCostValue = getDoubleValue(args, 0, 50, 200);
        String bottlePriceValue = getDoubleValue(args, 1, 20, 100);
        String capacityValue = getIntValue(args, 2, 300, 1000);
        String requestedMlValue = getIntValue(args, 3, 50, 200);
        String initialThirstValue = getIntValue(args, 4, 250, 500);

        try{
            int requestedMl = intReader.read(requestedMlValue);

            Cane cane = new Cane("Пропавшая трость", caneCostValue, true, doubleReader);
            Bottle bottle = new Bottle("Бутылка газированной воды с сиропом", bottlePriceValue, doubleReader);
            Capacity capacity = new Capacity(capacityValue, intReader);
            Skupperfield skupperfield = new Skupperfield("Скуперфильд", initialThirstValue, cane.cost(), intReader);

            int angle = 20 + (int) (Math.random()*41);
            try{
                bottle.tiltTo(angle);
            } catch (InvalidTiltException exception) {
                System.out.println(exception.getMessage());
                return;
            }
            System.out.println(bottle.getName() + " между тем наклонилась от тряски больше, и вода полилась из ней тонкой струйкой.");
            skupperfield.accountForBottle(bottle.getPrice());

            try {
                while (capacity.getRem() > 0 && skupperfield.getThirst() > 0) {
                    angle = Math.min(180, angle + 15 + (int) (Math.random() * 26));
                    bottle.tiltTo(angle);
                    int amount = bottle.pourInto(skupperfield, capacity, requestedMl);
                }
            } catch (BottleEmptyException exception) {
                System.out.println(exception.getMessage());
            } catch (InvalidTiltException exception) {
                System.out.println(exception.getMessage());
            }

            skupperfield.beginDreaming();
            try {
                TripCalculation calculation = skupperfield.calculateTrips(cane, bottle);
                ArrayList<TrainTrip> trips = skupperfield.createTrips(calculation, "Поездка для условного возмещения расходов");
                System.out.println("Он делит стоимость " + cane.name() +" на стоимость " +bottle.getName()+".");
                System.out.println("Ему потребуется " + calculation.trips() + " железнодорожных поездок, которые пришлось бы совершить, чтоб вернуть сумму денег, затраченных на покупку " + cane.name() + ".");
            } catch (IllegalArgumentException exception) {
                System.out.println("Не удалось выполнить расчёт: " + exception.getMessage());
            }
            
            skupperfield.becomeHappy();
            bottle.overturn();
            bottle.fall();
        }
        catch (IllegalArgumentException exception) {
            System.out.println("Некорректные входные данные: " + exception.getMessage());
            printUsage();
        }
    }

    private static void printUsage(){
        System.out.println("Порядок аргументов:");
        System.out.println("[стоимость трости] [стоимость бутылки] [вместимость мл] [объём за раз] [начальная жажда]");
        System.out.println("Неуказанные значения генерируются случайно, для пропуска отдельного параметра используйте дефис (-)");
    }

    private static String getDoubleValue(String[] args, int index, double min, double max){
        if (args.length > index && !args[index].equals("-")) return args[index];
        double value = min + Math.random() * (max-min);
        value = Math.round(value * 100.0) / 100.0;
        return String.valueOf(value);
    }

    private static String getIntValue(String[] args, int index, int min, int max){
        if (args.length > index && !args[index].equals("-")) return args[index];
        int value = min + (int) (Math.random() * (max-min+1));
        return String.valueOf(value);
    }


}
