public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.0, "Circle - Madina"),
            new Taxi("GW-4410-23", 5.0, true),
            new IntercityBus("GT-8821-24", 49, 25.0, "STC"),
            new VipBus("GR-9901-25", 40, 30.0, "VIP Jeoun", true)
        };

        double distanceKm = 20.0;
        for (Vehicle v : vehicles) {
            System.out.printf("%s | 20km Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(distanceKm));
        }
    }
}
