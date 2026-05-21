package main.java.review2;

interface IGPS{

    void getCurrentLocation();
    void updateLocation(String location);
}

abstract class Vehicle{

    private String vehicleId;
    private String driverName;
    protected double ratePerKm;

    public Vehicle(String vehicleId, String driverName, double ratePerKm) {
        this.vehicleId = vehicleId;
        this.driverName = driverName;
        this.ratePerKm = ratePerKm;
    }

    public abstract double calculateFare(double distance);

    public void getVehicleDetails() {
        System.out.println("Vehicle ID: " + vehicleId + ", Driver: " + driverName);
    }
}

class Car extends Vehicle implements IGPS {
    public Car(String id, String driver) {
        super(id, driver, 15);
    }

    public double calculateFare(double distance) {
        return distance * ratePerKm;
    }

    public void getCurrentLocation() {
        System.out.println("Car location: Sector 7");
    }

    public void updateLocation(String loc) {
        System.out.println("Car updated to: " + loc);
    }
}

class Bike extends Vehicle implements IGPS{

    public Bike (String id, String driver){
        super(id, driver, 10);
    }

    public double calculateFare(double distance) {
        return distance * ratePerKm;
    }

    public void getCurrentLocation() {
        System.out.println("Bike location: Sector 9");
    }

    public void updateLocation(String loc) {
        System.out.println("Bike updated to: " + loc);
    }
}

class Auto extends Vehicle implements IGPS{

    public Auto(String id, String driver){
        super(id, driver, 20);
    }

    public double calculateFare(double distance) {
        return distance * ratePerKm;
    }

    public void getCurrentLocation() {
        System.out.println("Auto location: Sector 10");
    }

    public void updateLocation(String loc) {
        System.out.println("Auto updated to: " + loc);
    }
}

public class RideHailing {

    public static void main(String[] args) {

        Vehicle v1 = new Car("1234", "Ram");
        Vehicle v2 = new Bike("5678", "Nitin");
        Vehicle v3 = new Auto("91011", "Deep");

        double distance = 10;

        System.out.println(v1.calculateFare(distance));
        System.out.println(v2.calculateFare(distance));
        System.out.println(v3.calculateFare(distance));

    }
}
