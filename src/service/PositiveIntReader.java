package service;

public class PositiveIntReader extends PositiveValueReader{
    @Override public Integer read(String value){
        int number;
        try{ number = Integer.parseInt(value);}
        catch (NumberFormatException exception){
            throw new IllegalArgumentException("Некорректное значение, ведите целое число.", exception);}
        if (number<=0){
            throw new IllegalArgumentException("Число должно быть больше нуля.");
        }
        return number;
    }
}
