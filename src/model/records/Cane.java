package model.records;
import service.*;

public record Cane(String name, double cost, boolean lost) {
    public Cane(String name, String cost, boolean lost, PositiveDoubleReader reader){
        this(name, reader.read(cost).doubleValue(), lost);
    }
}
