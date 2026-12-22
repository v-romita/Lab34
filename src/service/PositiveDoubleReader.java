package service;

public class PositiveDoubleReader extends PositiveValueReader{
    @Override public Double read(String value){
        double number;
        try{ number = Double.parseDouble(value);}
        catch(NumberFormatException exception){
            throw new IllegalArgumentException("Некорректное значение, введите вещественное число", exception);}
        if (!Double.isFinite(number) || number<=0){
            throw new IllegalArgumentException("Число должно быть больше нуля");}
        return number;
    }
}
