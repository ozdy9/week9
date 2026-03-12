package main;
//Single Responsibility Principle
public class Driver {

    private String name;
    private String country;
    private int totalPoints;
    private RallyCar car;

    // Static variable will be shared by all Drivers
    private static int totalDrivers = 0;
    //constructor
    public Driver(String name, String country, RallyCar car) {
        this.name = name;
        this.country = country;
        this.car = car;
        this.totalPoints = 0;
        totalDrivers++;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public RallyCar getCar() {
        return car;
    }

    public void setCar(RallyCar car) {
        this.car = car;
    }

    public void addPoints(int points) {
        totalPoints += points;
    }

    public static int getTotalDrivers() {
        return totalDrivers;
    }
}

