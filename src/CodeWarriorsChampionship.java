import java.util.ArrayList;
import java.util.Scanner;

public class CodeWarriorsChampionship {
    private static ArrayList<String> teamNames = new ArrayList<>();
    private static ArrayList<ArrayList<Double>> teamScores = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== CODEWARRIORS CHAMPIONSHIP 2025 ===");

        inputTournamentData();

        System.out.println("\n=== TOURNAMENT STATISTICS ===");
        for (int i = 0; i < teamNames.size(); i++) {
            String teamName = teamNames.get(i);
            ArrayList<Double> scores = teamScores.get(i);
            double[] scoresArray = new double[scores.size()];
            for (int j = 0; j < scores.size(); j++) {
                scoresArray[j] = scores.get(j);
            }
            System.out.println(calculateTeamStats(teamName, scoresArray));
        }

        System.out.println("\n=== FINAL RANKINGS ===");
        determineWinners();

        System.out.println("\n=== SPECIAL AWARDS ===");
        specialAwards();

        scanner.close();
    }

    public static void inputTournamentData() {
        int numTeams = 0;

        while (true) {
            System.out.print("Enter number of teams (3-10): ");
            numTeams = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (numTeams >= 3 && numTeams <= 10) {
                break;
            } else {
                System.out.println("Invalid! Must be between 3-10.");
            }
        }

        for (int i = 0; i < numTeams; i++) {
            System.out.println("\n--- Team " + (i + 1) + " ---");
            System.out.print("Team name: ");
            String teamName = scanner.nextLine();
            teamNames.add(teamName);

            ArrayList<Double> scores = new ArrayList<>();
            System.out.println("Enter 5 match scores (0-100):");

            // Input 5 skor pertandingan dengan validasi
            for (int j = 0; j < 5; j++) {
                double score = -1;
                while (true) {
                    System.out.print("Match " + (j + 1) + ": ");
                    score = scanner.nextDouble();

                    if (score >= 0 && score <= 100) {
                        break;
                    } else {
                        System.out.println("Invalid! Score must be between 0-100.");
                    }
                }
                scores.add(score);
            }
            scanner.nextLine(); // consume newline
            teamScores.add(scores);
        }
    }

    public static String calculateTeamStats(String teamName, double[] scores) {
        // Hitung rata-rata
        double sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }
        double average = sum / scores.length;


        double highest = scores[0];
        double lowest = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > highest) {
                highest = scores[i];
            }
            if (scores[i] < lowest) {
                lowest = scores[i];
            }
        }

        String performance;
        if (average >= 85) {
            performance = "OUTSTANDING";
        } else if (average >= 70) {
            performance = "EXCELLENT";
        } else if (average >= 60) {
            performance = "GOOD";
        } else {
            performance = "NEEDS IMPROVEMENT";
        }


        double range = highest - lowest;
        String consistency;
        if (range <= 15) {
            consistency = "HIGHLY CONSISTENT";
        } else if (range <= 30) {
            consistency = "CONSISTENT";
        } else {
            consistency = "INCONSISTENT";
        }


        double predictedScore = predictNextScore(scores);


        StringBuilder result = new StringBuilder();
        result.append("\nTeam: ").append(teamName).append("\n");
        result.append(String.format("Average Score: %.2f\n", average));
        result.append(String.format("Highest: %.0f | Lowest: %.0f\n", highest, lowest));
        result.append("Performance: ").append(performance).append("\n");
        result.append("Consistency: ").append(consistency).append(String.format(" (Range: %.0f)\n", range));
        result.append(String.format("Predicted Next Score: %.2f", predictedScore));

        return result.toString();
    }


    public static void determineWinners() {

        ArrayList<TeamRanking> rankings = new ArrayList<>();

        for (int i = 0; i < teamNames.size(); i++) {
            String name = teamNames.get(i);
            ArrayList<Double> scores = teamScores.get(i);

            double total = 0;
            for (int j = 0; j < scores.size(); j++) {
                total += scores.get(j);
            }
            double average = total / scores.size();

            rankings.add(new TeamRanking(name, total, average));
        }


        for (int i = 0; i < rankings.size() - 1; i++) {
            for (int j = 0; j < rankings.size() - i - 1; j++) {
                if (rankings.get(j).total < rankings.get(j + 1).total) {
                    TeamRanking temp = rankings.get(j);
                    rankings.set(j, rankings.get(j + 1));
                    rankings.set(j + 1, temp);
                }
            }
        }


        if (rankings.size() >= 1) {
            TeamRanking champion = rankings.get(0);
            System.out.printf("🥇 Champion: %s - Total: %.0f - Average: %.2f\n",
                    champion.name, champion.total, champion.average);
        }

        if (rankings.size() >= 2) {
            TeamRanking runnerUp = rankings.get(1);
            System.out.printf("🥈 Runner Up: %s - Total: %.0f - Average: %.2f\n",
                    runnerUp.name, runnerUp.total, runnerUp.average);
        }

        if (rankings.size() >= 3) {
            TeamRanking third = rankings.get(2);
            System.out.printf("🥉 Third Place: %s - Total: %.0f - Average: %.2f\n",
                    third.name, third.total, third.average);
        }
    }


    public static void specialAwards() {
        // 1. Most Improved Team
        String mostImprovedTeam = "";
        double maxImprovement = 0;

        for (int i = 0; i < teamNames.size(); i++) {
            ArrayList<Double> scores = teamScores.get(i);
            double improvement = scores.get(4) - scores.get(0); // skor terakhir - skor pertama

            if (improvement > maxImprovement) {
                maxImprovement = improvement;
                mostImprovedTeam = teamNames.get(i);
            }
        }

        if (maxImprovement > 0) {
            System.out.printf("🏆 Most Improved Team: %s (+%.0f points)\n",
                    mostImprovedTeam, maxImprovement);
        }


        String comebackKing = "";
        double maxComebackScore = -1;

        for (int i = 0; i < teamNames.size(); i++) {
            ArrayList<Double> scores = teamScores.get(i);


            double firstThreeAvg = (scores.get(0) + scores.get(1) + scores.get(2)) / 3.0;


            double lastTwoAvg = (scores.get(3) + scores.get(4)) / 2.0;


            double comeback = lastTwoAvg - firstThreeAvg;

            if (comeback > maxComebackScore) {
                maxComebackScore = comeback;
                comebackKing = teamNames.get(i);
            }
        }

        System.out.println("⚡ Comeback King: " + comebackKing);


        String consistencyMaster = "";
        double minRange = Double.MAX_VALUE;

        for (int i = 0; i < teamNames.size(); i++) {
            ArrayList<Double> scores = teamScores.get(i);

            double highest = scores.get(0);
            double lowest = scores.get(0);

            for (int j = 1; j < scores.size(); j++) {
                if (scores.get(j) > highest) {
                    highest = scores.get(j);
                }
                if (scores.get(j) < lowest) {
                    lowest = scores.get(j);
                }
            }

            double range = highest - lowest;

            if (range < minRange) {
                minRange = range;
                consistencyMaster = teamNames.get(i);
            }
        }

        System.out.printf("🎯 Consistency Master: %s (Range: %.0f)\n",
                consistencyMaster, minRange);
    }


    public static double predictNextScore(double[] scores) {

        double totalChange = 0;
        for (int i = 1; i < scores.length; i++) {
            totalChange += (scores[i] - scores[i - 1]);
        }
        double avgChange = totalChange / (scores.length - 1);


        double prediction = scores[scores.length - 1] + avgChange;


        if (prediction < 0) {
            prediction = 0;
        } else if (prediction > 100) {
            prediction = 100;
        }


        return Math.round(prediction * 100.0) / 100.0;
    }


    static class TeamRanking {
        String name;
        double total;
        double average;

        TeamRanking(String name, double total, double average) {
            this.name = name;
            this.total = total;
            this.average = average;
        }
    }
}