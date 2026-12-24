// Name: Agyei Christabel Adwoa
// Student ID: 22444432
// Question: 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1111-24", 5, 5),
            new Trotro("GR-1234-24", 15, 5, "Madina - Circle"),
            new Taxi("GT-2222-24", 5, true),
            new IntercityBus("AS-3333-24", 40, 5, "STC"),
            new VipBus("GW-4444-24", 30, 5, "VIP", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for 20 km: GHS " + String.format("%.2f", v.calculateFare(20)));
        }
    }
}