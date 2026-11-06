package spacetaxi;

public interface Vehicle {
    String fly();

    String teleport();

    String dock(String station);

    String refuelPlasma(int liters);
}
