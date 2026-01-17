//Each line of the file contains the home team, visiting team, home team points, and visiting team points, all separated by commas.

import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class SportStatistics {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int numG = 0;
        int homeW = 0;
        int homeL = 0;

        System.out.println("File?");
        String input = scan.nextLine();

        System.out.println("Team name?");
        String searchFor = scan.nextLine();

        ArrayList<Stats> teamRec = readSportsStats(input);

        for (Stats team : teamRec) {
            String conv = String.valueOf(team);
            System.out.println(team);

            String homeT = team.getTeam();
            String OppT = team.oppT();
            int homeP = team.homeP();
            int oppP = team.oppP();

            if ((searchFor).contains(team.getTeam()) || (searchFor).contains(team.oppT())) {
                numG++;
            }
            if ((searchFor).contains(homeT) && homeP > oppP){
                homeW++;
            }
            if ((searchFor).contains(homeT) && homeP < oppP) {
                homeL++;
            }
            if ((searchFor).contains(OppT) && oppP > homeP ) {
                homeW++;
            }
            if ((searchFor).contains(OppT) && homeP > oppP ) {
                homeL++;
            }
        }
        System.out.println("Games: " + numG);
        System.out.println("Wins: " + homeW);
        System.out.println("Losses: " + homeL);
    }

    public static ArrayList<Stats> readSportsStats(String input) {
        ArrayList<Stats> team = new ArrayList<>();

        try ( Scanner scannee = new Scanner(Paths.get(input))) {
            while (scannee.hasNextLine()) {
                String line = scannee.nextLine();//gets line

                String[] parts = line.split(",");//splits the line
                String home = parts[0];
                String visit = parts[1];
                int homePts = Integer.valueOf(parts[2]);
                int oppPts = Integer.valueOf(parts[3]);

                team.add(new Stats(home, visit, homePts, oppPts));
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return team;
    }
}
