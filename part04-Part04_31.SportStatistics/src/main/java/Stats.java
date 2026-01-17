
/**
 *
 * @author 13198
 */
public class Stats {

    private String name;
    private String oppT;
    private int teamP;
    private int oppP;

    public Stats(String name, String oppT, int teamP, int oppP) {
        this.name = name;
        this.oppT = oppT;
        this.teamP = teamP;
        this.oppP = oppP;
    }

    public String getTeam() {
        return name;
    }
    public String oppT() {
        return oppT;
    }
    public int homeP() {
        return teamP;
    }

    public int oppP() {
        return oppP;
    }
    

    @Override
    public String toString() {
        return "home team: " + this.name + ", opposing team: " + this.oppT + ", home team's score: " + teamP + ", opposing team's score: " + oppP;
    }
}
