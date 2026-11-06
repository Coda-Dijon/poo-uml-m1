package spacetaxi;

public class Teleporter extends Taxi {
    public Teleporter() {
        capacity = 1;
    }

    public String name() {
        return "Téléporteur";
    }

    public String fly() {
        throw new UnsupportedOperationException("un téléporteur ne vole pas");
    }

    public String teleport() {
        return "Bzzzt ! Téléportation";
    }

    public String dock(String station) {
        return "";
    }

    public String refuelPlasma(int liters) {
        throw new UnsupportedOperationException("un téléporteur ne consomme pas de plasma");
    }
}
