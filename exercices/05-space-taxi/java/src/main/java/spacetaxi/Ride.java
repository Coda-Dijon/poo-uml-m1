package spacetaxi;

public class Ride {
    public int id;
    public String passenger;
    public Taxi taxi;
    public String from;
    public String to;
    public double price;
    public String status;

    public Ride(int id, String passenger, Taxi taxi, String from, String to, double price) {
        this.id = id;
        this.passenger = passenger;
        this.taxi = taxi;
        this.from = from;
        this.to = to;
        this.price = price;
    }
}
