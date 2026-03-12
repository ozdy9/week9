package main;
//Dependency Inversion Principle

public class ChampionshipManager {
    private static ChampionshipManager instance;

    private Driver[] drivers;
    private RallyRaceResult[] raceResults;
    private int driverCount;
    private int raceCount;

    private ChampionshipManager(int maxDrivers, int maxRaces) {
        drivers = new Driver[maxDrivers];
        raceResults = new RallyRaceResult[maxRaces];
        driverCount = 0;
        raceCount = 0;
        
    }

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager(20, 20);
        }
        return instance;
    }

    public static ChampionshipManager getInstance(int maxDrivers, int maxRaces) {
        if (instance == null) {
            instance = new ChampionshipManager(maxDrivers, maxRaces);
        } else {
            System.out.println("ChampionshipManager already exists.");
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        if (driverCount < drivers.length) {
            drivers[driverCount] = driver;
            driverCount++;
            
        }
    }

    public void addRaceResult(RallyRaceResult result) {
        if (raceCount < raceResults.length) {
            raceResults[raceCount] = result;
            raceCount++;
        }
    }

    public Driver[] getDrivers() {
        return drivers;
    }

    public RallyRaceResult[] getRaceResults() {
        return raceResults;
    }

    public int getDriverCount() {
        return driverCount;
    }

    public int getRaceCount() {
        return raceCount;
    }

    public static void displayStandings() {
        ChampionshipManager manager = getInstance();

        

        for (int i = 0; i < manager.driverCount - 1; i++) {
            for (int j = 0; j < manager.driverCount - i - 1; j++) {
                if (manager.drivers[j].getTotalPoints() < manager.drivers[j + 1].getTotalPoints()) {
                    Driver temp = manager.drivers[j];
                    manager.drivers[j] = manager.drivers[j + 1];
                    manager.drivers[j + 1] = temp;
                }
            }
        }

        for (int i = 0; i < manager.driverCount; i++) {
            System.out.println((i + 1) + ". " + manager.drivers[i].getName()
                    + " (" + manager.drivers[i].getCountry() + "): "
                    + manager.drivers[i].getTotalPoints() + " points");
        }
    }

    public static Driver findLeadingDriver() {
        ChampionshipManager manager = getInstance();

        if (manager.driverCount == 0) {
            return null;
        }

        Driver leader = manager.drivers[0];
        for (int i = 1; i < manager.driverCount; i++) {
            if (manager.drivers[i].getTotalPoints() > leader.getTotalPoints()) {
                leader = manager.drivers[i];
            }
        }
        return leader;
    }

    public static int calculateTotalChampionshipPoints() {
        ChampionshipManager manager = getInstance();
        int total = 0;

        for (int i = 0; i < manager.driverCount; i++) {
            total += manager.drivers[i].getTotalPoints();
        }

        return total;
    }
}