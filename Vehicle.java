package Lab1;
public abstract class Vehicle {

    protected String make;
    protected String model;
    protected int year;
    protected String tank;


    public Vehicle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.tank = "empty";
    }

    public String getInfo() {
        return "Year: " + year + " " + "Make: " +  make + " " + "Model: " +  model;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public String getTank() {
        return tank;
    }

    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();

}

interface Automobile {
    int MIN_DOORS = 2;
    int MAX_DOORS = 4;
    void honk();
    void getNoOfDoors();

}

class Motorcycle extends Vehicle {

    public Motorcycle(String make, String model, int year) {
        super(make, model, year);
    }

    @Override
    public void accelerate() {
        if (tank.equals("full")) {

        System.out.println("Motorcycle is accelerating.");
        } else {
            System.out.println("Motorcycle cannot accelerate. Tank is empty.");
        }
    }

    @Override
    public void stop() {
        System.out.println("Motorcycle is stopping.");
    }

    @Override
    public void gas() {
        System.out.println("Motorcycle is refueling.");
        tank="full";
    }
}

class Bus extends Vehicle {

    private int capacity;
    private int onBoard;

    public Bus(String make, String model, int year) {
        super(make, model, year);
    }

    @Override
    public void accelerate() {
        if (tank.equals("full")) {
            System.out.println("Bus is accelerating.");
        } else {
            System.out.println("Bus cannot accelerate. Tank is empty.");
        }
    }

    @Override
    public void stop() {
        System.out.println("Bus is stopping.");
    }

    @Override
    public void gas() {
        System.out.println("Bus is refueling.");
        tank="full";
    }

    public void boardPassengers(int passengers) {
        if (onBoard + passengers <= capacity) {
            onBoard += passengers;
            System.out.println(passengers + " passengers boarded the bus.");
        } else {
            System.out.println("Cannot board " + passengers + " passengers. Bus is at full capacity.");
        }
    }
}

class Sedan extends Vehicle implements Automobile {

    private int noOfDoors;

    public Sedan(String make, String model, int year) {
        super(make, model, year);
        this.noOfDoors = 4;
    }

    @Override
    public void accelerate() {
        if (tank.equals("full")) {
            System.out.println("Sedan is accelerating.");
        } else {
            System.out.println("Sedan cannot accelerate. Tank is empty.");
        }
    }

    public void accelerate(int increaseMpH) {
        if (tank.equals("full")) {
            System.out.println("Sedan accelerates by " + increaseMpH + " mph.");
        } else {
            System.out.println("Sedan cannot accelerate. Tank is empty.");
        }
    }

    public void accelerate(String mode) {
        if (tank.equals("full")) {
            System.out.println("Sedan is accelerating in " + mode + " mode.");
        } else {
            System.out.println("Sedan cannot accelerate. Tank is empty.");
        }
    }

    @Override
    public void stop() {
        System.out.println("Sedan is stopping.");
    }

    @Override
    public void gas() {
        System.out.println("Sedan is refueling.");
        tank = "full";
    }

    @Override
    public void honk() {
        System.out.println("Sedan goes beep beep!");
    }

    @Override
    public void getNoOfDoors() {
        System.out.println("Sedan has " + noOfDoors + " doors.");
    }
}

class SportsCar extends Vehicle implements Automobile {

    private int noOfDoors;

    public SportsCar(String make, String model, int year) {
        super(make, model, year);
        this.noOfDoors = 2;
    }

    @Override
    public void accelerate() {
        if (tank.equals("full")) {
            System.out.println("SportsCar is accelerating.");
        } else {
            System.out.println("SportsCar cannot accelerate. Tank is empty.");
        }
    }

    @Override
    public void stop() {
        System.out.println("SportsCar is stopping.");
    }

    @Override
    public void gas() {
        System.out.println("SportsCar is refueling.");
        tank = "full";
    }

    @Override
    public void honk() {
        System.out.println("SportsCar goes honk honk!");
    }

    @Override
    public void getNoOfDoors() {
        System.out.println("SportsCar has " + noOfDoors + " doors.");
    }
}
