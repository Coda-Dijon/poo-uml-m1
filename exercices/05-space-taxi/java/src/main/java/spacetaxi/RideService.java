package spacetaxi;

import java.util.ArrayList;
import java.util.List;

public class RideService {
    private final List<Ride> rides = new ArrayList<>();
    private int nextId = 1;

    public Ride book(String passenger, String vehicleType, String from, String to, int seats) {
        Taxi taxi = switch (vehicleType) {
            case "SHUTTLE" -> new Shuttle();
            case "TELEPORTER" -> new Teleporter();
            case "HYPERWAGON" -> new HyperWagon();
            case "CARGO" -> new CargoShip();
            default -> throw new IllegalArgumentException("Type inconnu : " + vehicleType);
        };
        if (!(taxi instanceof CargoShip)) {
            taxi.addPassengers(seats);
        }
        double price = switch (vehicleType) {
            case "SHUTTLE" -> 12 + 3 * StarMap.lightYears(from, to);
            case "TELEPORTER" -> 80;
            case "CARGO" -> 200;
            default -> 25 + 1.5 * StarMap.lightYears(from, to);
        };
        new GalacticBankClient().debitAccount(passenger, price, 42);
        Ride ride = new Ride(nextId++, passenger, taxi, from, to, price);
        ride.status = "WAITING";
        rides.add(ride);
        new HoloNotifier().send(passenger, "Course " + ride.id + " confirmée : " + taxi.name() + ", " + from + " → " + to + ", " + price + " crédits");
        return ride;
    }

    public void start(int rideId) {
        Ride ride = find(rideId);
        if (!ride.status.equals("WAITING")) {
            throw new IllegalStateException("la course " + rideId + " n'est pas en attente (" + ride.status + ")");
        }
        if (ride.taxi instanceof Teleporter) {
            System.out.println(ride.taxi.teleport());
        } else {
            System.out.println(ride.taxi.fly());
        }
        ride.status = "FLYING";
    }

    public void complete(int rideId) {
        Ride ride = find(rideId);
        if (!ride.status.equals("FLYING")) {
            throw new IllegalStateException("la course " + rideId + " n'est pas en vol (" + ride.status + ")");
        }
        if (!(ride.taxi instanceof Teleporter)) {
            System.out.println(ride.taxi.dock(ride.to));
            System.out.println(ride.taxi.refuelPlasma(50));
        }
        ride.status = "ARRIVED";
        new HoloNotifier().send(ride.passenger, "Bienvenue à " + ride.to + ". Merci d'avoir voyagé avec Space Taxi !");
    }

    public void cancel(int rideId) {
        Ride ride = find(rideId);
        if (ride.status.equals("FLYING") || ride.status.equals("ARRIVED")) {
            throw new IllegalStateException("la course " + rideId + " ne peut plus être annulée (" + ride.status + ")");
        }
        ride.status = "CANCELLED";
        new GalacticBankClient().creditAccount(ride.passenger, ride.price, 42);
        new HoloNotifier().send(ride.passenger, "Course " + rideId + " annulée, vous êtes remboursé");
    }

    public double revenue() {
        double total = 0;
        for (Ride ride : rides) {
            if (!ride.status.equals("CANCELLED")) {
                total += ride.price;
            }
        }
        return total;
    }

    public List<Ride> rides() {
        return rides;
    }

    private Ride find(int rideId) {
        for (Ride ride : rides) {
            if (ride.id == rideId) {
                return ride;
            }
        }
        throw new IllegalArgumentException("course inconnue : " + rideId);
    }
}
