public class Main {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[3];
        vehicles[0] = new Car("Audi", "A3", 2026, 2);
        vehicles[1] = new Motorcycle("Harley", "Sportster", 2019, true);
        vehicles[2] = new Car("Mercedes", "E-Class", 2026, 4);
        for (Vehicle v : vehicles) {
            v.displayInfo();
        }
    }
}