package spacetaxi;

public class Main {
    public static void main(String[] args) {
        RideService service = new RideService();

        System.out.println("=== 1. Réservations ===");
        book(service, "Léa", "SHUTTLE", "Terre", "Proxima b", 2);
        book(service, "Omar", "TELEPORTER", "Terre", "Trappist-1e", 1);
        book(service, "Yuki", "HYPERWAGON", "Proxima b", "Kepler-186f", 10);
        book(service, "Fret Express", "CARGO", "Terre", "Proxima b", 0);
        book(service, "Nina", "SHUTTLE", "Terre", "Proxima b", 5);
        book(service, "Zed", "SUBMARINE", "Terre", "Proxima b", 1);

        System.out.println();
        System.out.println("=== 2. Départs ===");
        start(service, 1);
        start(service, 2);
        start(service, 3);
        start(service, 1);

        System.out.println();
        System.out.println("=== 3. Arrivées et annulations ===");
        complete(service, 1);
        complete(service, 2);
        cancel(service, 4);
        cancel(service, 3);

        System.out.println();
        System.out.println("=== 4. Bilan ===");
        for (Ride ride : service.rides()) {
            System.out.println("Course " + ride.id + " (" + ride.passenger + ", " + ride.taxi.name() + ") : " + ride.status);
        }
        System.out.println("Chiffre d'affaires : " + service.revenue() + " crédits");
    }

    private static void book(RideService service, String passenger, String type, String from, String to, int seats) {
        try {
            service.book(passenger, type, from, to, seats);
        } catch (RuntimeException e) {
            System.out.println("Réservation refusée pour " + passenger + " : " + e.getMessage());
        }
    }

    private static void start(RideService service, int rideId) {
        try {
            service.start(rideId);
        } catch (RuntimeException e) {
            System.out.println("Départ refusé : " + e.getMessage());
        }
    }

    private static void complete(RideService service, int rideId) {
        try {
            service.complete(rideId);
        } catch (RuntimeException e) {
            System.out.println("Arrivée refusée : " + e.getMessage());
        }
    }

    private static void cancel(RideService service, int rideId) {
        try {
            service.cancel(rideId);
        } catch (RuntimeException e) {
            System.out.println("Annulation refusée : " + e.getMessage());
        }
    }
}
