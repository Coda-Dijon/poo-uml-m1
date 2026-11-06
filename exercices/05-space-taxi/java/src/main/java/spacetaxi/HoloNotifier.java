package spacetaxi;

public class HoloNotifier {
    public void send(String recipient, String message) {
        System.out.println("[Holo → " + recipient + "] " + message);
    }
}
