package main;
//Single Responsibility Principle

public class ChampionshipStatistics {

    public static double calculateAveragePointsPerDriver(Driver[] drivers, int driverCount) {
        if (driverCount == 0) {
            return 0.0;
        }

        int totalPoints = 0;
        for (int i = 0; i < driverCount; i++) {
            totalPoints += drivers[i].getTotalPoints();
        }

        return (double) totalPoints / driverCount;
    }

    public static String findMostSuccessfulCountry(Driver[] drivers, int driverCount) {
        String bestCountry = "";
        int bestPoints = -1;

        for (int i = 0; i < driverCount; i++) {
            String currentCountry = drivers[i].getCountry();
            int countryPoints = 0;

            for (int j = 0; j < driverCount; j++) {
                if (drivers[j].getCountry().equals(currentCountry)) {
                    countryPoints += drivers[j].getTotalPoints();
                }
            }

            if (countryPoints >= bestPoints) {
                bestPoints = countryPoints;
                bestCountry = currentCountry;
            }
        }

        return bestCountry;
    }

    public static int countTotalRacesHeld() {
        return RallyRaceResult.getTotalRaces();
    }
}
