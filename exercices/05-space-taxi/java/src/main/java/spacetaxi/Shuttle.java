package spacetaxi;

public class Shuttle extends Taxi {
    public Shuttle() {
        capacity = 4;
    }

    public String name() {
        return "Navette";
    }

    public String fly() {
        return "La navette décolle";
    }

    public String teleport() {
        throw new UnsupportedOperationException("une navette ne se téléporte pas");
    }

    public String dock(String station) {
        return "La navette s'amarre à " + station;
    }

    public String refuelPlasma(int liters) {
        return "La navette fait le plein : " + liters + " L de plasma";
    }
}
