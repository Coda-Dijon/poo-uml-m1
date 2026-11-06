package spacetaxi;

public class CargoShip extends Taxi {
    public CargoShip() {
        capacity = 0;
    }

    public String name() {
        return "Cargo";
    }

    @Override
    public void addPassengers(int count) {
        throw new UnsupportedOperationException("un cargo ne transporte pas de passagers");
    }

    public String fly() {
        return "Le cargo décolle lourdement";
    }

    public String teleport() {
        throw new UnsupportedOperationException("un cargo ne se téléporte pas");
    }

    public String dock(String station) {
        return "Le cargo s'amarre à " + station;
    }

    public String refuelPlasma(int liters) {
        return "Le cargo fait le plein : " + liters + " L de plasma";
    }
}
