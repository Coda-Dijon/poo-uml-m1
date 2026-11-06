package spacetaxi;

public class HyperWagon extends Taxi {
    public HyperWagon() {
        capacity = 12;
    }

    public String name() {
        return "Hyperwagon";
    }

    public String fly() {
        return "Le wagon entre en hyperespace";
    }

    public String teleport() {
        throw new UnsupportedOperationException("un hyperwagon ne se téléporte pas");
    }

    public String dock(String station) {
        return "Le wagon s'amarre à " + station;
    }

    public String refuelPlasma(int liters) {
        return "Le wagon fait le plein : " + liters + " L de plasma";
    }
}
