class Kendaraan {
    private int wheels;
    private int numPassengers;

    public Kendaraan(int wheels, int numPassengers) {
        this.wheels = wheels;
        this.numPassengers = numPassengers;
    }

    public int getWheels() { return wheels; }
    public int getNumPassengers() { return numPassengers; }
}

class Car extends Kendaraan {
    private int numDoors;
    private boolean isElectric;

    public Car(int wheels, int numPassengers, int numDoors, boolean isElectric) {
        super(wheels, numPassengers);
        this.numDoors = numDoors;
        this.isElectric = isElectric;
    }

    public int getNumDoors() { return numDoors; }
    public boolean getIsElectric() { return isElectric; }
}

class Bicycle extends Kendaraan {
    private String bikeType;

    public Bicycle(int wheels, int numPassengers, String bikeType) {
        super(wheels, numPassengers);
        this.bikeType = bikeType;
    }

    public String getBikeType() { return bikeType; }
}

class Convertible extends Car {
    private String roofType;

    public Convertible(int wheels, int numPassengers, int numDoors, boolean isElectric, String roofType) {
        super(wheels, numPassengers, numDoors, isElectric);
        this.roofType = roofType;
    }

    public String getRoofType() { return roofType; }
}

public class VehicleHierarchy {
    public static void main(String[] args) {
        Convertible conv = new Convertible(4, 2, 2, false, "Soft Top");
        Bicycle bike = new Bicycle(2, 1, "Mountain Bike");
        System.out.println("Convertible - Roda: " + conv.getWheels() + ", Atap: " + conv.getRoofType());
        System.out.println("Bicycle     - Roda: " + bike.getWheels() + ", Tipe: " + bike.getBikeType());
    }
}
