package spacetaxi;

public abstract class Taxi implements Vehicle {
    protected int capacity;
    public int passengers;

    public void addPassengers(int count) {
        if (passengers + count > capacity) {
            throw new IllegalStateException("plus de place : " + capacity + " places maximum");
        }
        passengers += count;
    }

    public abstract String name();
}
