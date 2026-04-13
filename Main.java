package Lab1;

public class Main {
    public static void main(String[] args) {
        Sedan mySedan = new Sedan("Toyota", "Camry", 2020);
        mySedan.gas();

        mySedan.accelerate();

        mySedan.accelerate(20);
        mySedan.accelerate("sport");

        Vehicle vehicleRef = new Sedan("Honda", "Accord", 2024);
        vehicleRef.gas();
        vehicleRef.accelerate();
    }
}
