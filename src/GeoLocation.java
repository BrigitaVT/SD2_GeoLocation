
import java.util.Random;

public class GeoLocation {

    private double lat;
    private double lon;
    private static int numLocations = 0;

    public GeoLocation() {
        Random random = new Random();

        lat = random.nextDouble() * 180 - 90;
        lon = random.nextDouble() * 180 - 90;

        lat = Math.round(lat * 1000000) / 1000000.0;
        lon = Math.round(lon * 1000000) / 1000000.0;

        numLocations++;
    }

    public GeoLocation(double lat, double lon) {
        this.lat = lat;
        this.lon = lon;
        numLocations++;
    }

    public GeoLocation(GeoLocation location) {
        Random random = new Random();

        lat = location.lat + random.nextDouble() * 0.2 - 0.1;
        lon = location.lon + random.nextDouble() * 0.2 - 0.1;

        lat = Math.round(lat * 1000000) / 1000000.0;
        lon = Math.round(lon * 1000000) / 1000000.0;

        numLocations++;
    }

    public void print() {
        System.out.println("[" + lat + ", " + lon + "]");
    }

    public static int getNumLocations() {
        return numLocations;
    }

    public static double distance(GeoLocation a, GeoLocation b) {
        double r = 6370;

        double dLat = Math.toRadians(b.lat - a.lat);
        double dLon = Math.toRadians(b.lon - a.lon);

        double x = Math.pow(Math.sin(dLat / 2), 2)
                + Math.cos(Math.toRadians(a.lat))
                * Math.cos(Math.toRadians(b.lat))
                * Math.pow(Math.sin(dLon / 2), 2);

        double c = 2 * Math.atan2(Math.sqrt(x), Math.sqrt(1 - x));
        double distance = r * c;

        return Math.round(distance * 10) / 10.0;
    }

}
