package spacetaxi;

import java.util.Map;

public class StarMap {
    // Distance depuis la Terre, en années-lumière
    private static final Map<String, Integer> FROM_EARTH = Map.of(
            "Terre", 0,
            "Proxima b", 4,
            "Trappist-1e", 40,
            "Kepler-186f", 580);

    public static int lightYears(String from, String to) {
        if (!FROM_EARTH.containsKey(from) || !FROM_EARTH.containsKey(to)) {
            throw new IllegalArgumentException("destination inconnue");
        }
        return Math.abs(FROM_EARTH.get(to) - FROM_EARTH.get(from));
    }
}
