package main;
//Liskov Substitution Principle
public class GravelCar extends RallyCar {

    public GravelCar(String make, String model, int horsepower) {
        super(make, model, horsepower);
    }

    @Override
    public double calculatePerformance() {
        return getHorsepower() + 43.5;
    }
}
