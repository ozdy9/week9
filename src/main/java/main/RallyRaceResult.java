package main;
//Single Responsibility Principle
public class RallyRaceResult implements RaceResult {
    private String raceName;
    private String location;
    private String ground;

    private Driver[] drivers;
    private int[] positions;
    private int[] pointsAwarded;
    private int resultCount;

    private static int totalRaces = 0;

    public RallyRaceResult(String raceName, String location, String surface, int maxResults) {
        this.raceName = raceName;
        this.location = location;
        this.ground = ground;
        this.drivers = new Driver[maxResults];
        this.positions = new int[maxResults];
        this.pointsAwarded = new int[maxResults];
        this.resultCount = 0;
        totalRaces++;
    }
    //method to record result
    @Override
    public void recordResult(Driver driver, int position, int points) {
        if (resultCount < drivers.length) {
            drivers[resultCount] = driver;
            positions[resultCount] = position;
            pointsAwarded[resultCount] = points;
            driver.addPoints(points);
            resultCount++;
        }
    }
    //method to display results of the race
    @Override
    public void displayResults() {
        System.out.println("Race: " + raceName + " (" + location + ")");
        for (int i = 0; i < resultCount; i++) {
            System.out.println(" Position " + positions[i] + ": "+ drivers[i].getName() + " - " + pointsAwarded[i] + " points");
        }
    }

    public static int getTotalRaces() {
        return totalRaces;
    }
}