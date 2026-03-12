package main;


public class Main {
    public static void main(String[] args) {
        ChampionshipManager manager = ChampionshipManager.getInstance(10, 10);

        RallyCar gravelCar1 = new GravelCar("Toyota", "Yaris Rally1", 380);
        RallyCar gravelCar2 = new GravelCar("Ford", "Puma Rally1", 370);
        RallyCar asphaltCar1 = new AsphaltCar("Hyundai", "i20 N Rally1", 375);
        RallyCar asphaltCar2 = new AsphaltCar("Toyota", "Yaris Asphalt", 390);

        Driver ogier = new Driver("Sébastien Ogier", "France", gravelCar1);
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", asphaltCar2);
        Driver tanak = new Driver("Ott Tänak", "Estonia", gravelCar2);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", asphaltCar1);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        RallyRaceResult race1 = new RallyRaceResult("Rally Finland", "Jyväskylä", "Gravel", 10);
        race1.recordResult(ogier, 1, 25);
        race1.recordResult(tanak, 2, 18);
        race1.recordResult(rovanpera, 3, 15);
        race1.recordResult(neuville, 4, 12);
        manager.addRaceResult(race1);

        rovanpera.setCar(new GravelCar("Toyota", "Yaris Gravel Spec", 385));
        ogier.setCar(new AsphaltCar("Toyota", "Yaris Asphalt Spec", 390));

        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally", "Monaco", "Asphalt", 10);
        race2.recordResult(rovanpera, 1, 25);
        race2.recordResult(neuville, 2, 18);
        race2.recordResult(ogier, 3, 15);
        race2.recordResult(tanak, 4, 12);
        manager.addRaceResult(race2);

        ChampionshipManager.displayStandings();

        System.out.println("===== CHAMPIONSHIP LEADER =====");
        Driver leader = ChampionshipManager.findLeadingDriver();
        if (leader != null) {
            System.out.println(leader.getName() + " with " + leader.getTotalPoints() + " points");
        }

        System.out.println("===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + Driver.getTotalDrivers());
        System.out.println("Total Races: " + ChampionshipStatistics.countTotalRacesHeld());

        double average = ChampionshipStatistics.calculateAveragePointsPerDriver(
                manager.getDrivers(), manager.getDriverCount());
        String averageText = String.format("%.2f", average).replace('.', ',');
        System.out.println("Average Points Per Driver: " + averageText);

        System.out.println("Most Successful Country: " +
                ChampionshipStatistics.findMostSuccessfulCountry(manager.getDrivers(), manager.getDriverCount()));
        System.out.println("Total Championship Points: " +
                ChampionshipManager.calculateTotalChampionshipPoints());

        System.out.println("===== RACE RESULTS =====");
        for (int i = 0; i < manager.getRaceCount(); i++) {
            manager.getRaceResults()[i].displayResults();
        }

        System.out.println("===== CAR PERFORMANCE RATINGS =====");
        System.out.println("Gravel Car Performance: " + gravelCar1.calculatePerformance());
        System.out.println("Asphalt Car Performance: " + asphaltCar1.calculatePerformance());
    }
}