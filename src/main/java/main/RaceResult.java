package main;
//Interface Segregation Principle

public interface RaceResult {
    void recordResult(Driver driver, int position, int points);
    void displayResults();
}
