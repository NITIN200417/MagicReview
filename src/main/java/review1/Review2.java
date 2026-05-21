//Problem 2: Vehicle Rental Application
//Problem Statement
//Design a console-based Vehicle Rental Application using Object-Oriented Programming.
//Requirements:
//        • Create base class Vehicle class with:
//        o VehicleId, Brand
//o protected rentPerDay
//• Derive:
//o Bike class → ₹100/day
//o Car class → ₹500/day
//o Truck class → ₹1000/day
//• Define IRentable interface with CalculateRent(int days)
//        • Create Customer class
//• Use runtime object handling to calculate rent
//
//        Constraints
//• 1 ≤ VehicleId ≤ 100000
//        • 1 ≤ Days ≤ 365
//        • Days must be positive
//• Fixed rent per vehicle type
//
//Input Format
//Enter Customer Name
//Enter Vehicle Type (1-Bike, 2-Car, 3-Truck)
//Enter VehicleId
//Enter Brand
//Enter Number of Days
//
//Output Format
//--- Rental Details ---
//Customer: XXX
//Vehicle: XXX
//Brand: XXX
//Days: XXX
//
//Total Rent: ₹XXXX
//
//Sample Input 1
//Rishi
//2
//        201
//Hyundai
//3
//Sample Output 1
//        --- Rental Details ---
//Customer: Rishi
//Vehicle: Car
//Brand: Hyundai
//Days: 3
//Total Rent: ₹1500
//
//Sample Input 2
//Aman
//1
//        202
//Honda
//5
//Sample Output 2
//        --- Rental Details ---
//Customer: Aman
//Vehicle: Bike
//Brand: Honda
//Days: 5
//Total Rent: ₹500

package main.java.review1;
import java.util.Scanner;

interface IRentable {
    int calculateRent(int days);
}

abstract class Vehicle1 implements IRentable {
    protected int vehicleId;
    protected String brand;
    protected int rentPerDay;

    public Vehicle1(int vehicleId, String brand, int rentPerDay) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }

    public String getBrand() {
        return brand;
    }

    public abstract String getVehiclesType();
}

class Bikes extends Vehicle1{

    public Bikes(int vehicleId, String brand) {
        super(vehicleId, brand, 100);
    }

    @Override
    public int calculateRent(int days) {
        return rentPerDay * days;
    }

    @Override
    public String getVehiclesType() {
        return "Bike";
    }
}

class Cars extends Vehicle1 {

    public Cars(int vehicleId, String brand) {
        super(vehicleId, brand, 500);
    }

    @Override
    public int calculateRent(int days) {
        return rentPerDay * days;
    }

    @Override
    public String getVehiclesType() {
        return "Car";
    }
}

class Trucks extends Vehicle1 {

    public Trucks(int vehicleId, String brand) {
        super(vehicleId, brand, 1000);
    }

    @Override
    public int calculateRent(int days) {
        return rentPerDay * days;
    }

    @Override
    public String getVehiclesType() {
        return "Truck";
    }
}

class Customer {
    private String name;

    public Customer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

public class Review2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String customerName = sc.nextLine();
        int type = sc.nextInt();
        int vehicleId = sc.nextInt();
        sc.nextLine();
        String brand = sc.nextLine();
        int days = sc.nextInt();

        if (days <= 0) {
            System.out.println("Invalid number of days");
            return;
        }

        Customer customer = new Customer(customerName);

        Vehicle1 vehicle = null;


        if (type == 1) {
            vehicle = new Bikes(vehicleId, brand);
        } else if (type == 2) {
            vehicle = new Cars(vehicleId, brand);
        } else if (type == 3) {
            vehicle = new Trucks(vehicleId, brand);
        } else {
            System.out.println("Invalid vehicle type");
            return;
        }

        int totalRent = vehicle.calculateRent(days);

        System.out.println("--- Rental Details ---");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Vehicle: " + vehicle.getVehiclesType());
        System.out.println("Brand: " + vehicle.getBrand());
        System.out.println("Days: " + days);
        System.out.println("Total Rent: ₹" + totalRent);
    }
}