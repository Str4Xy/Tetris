package gui.Views.LeaderBoardView;

public class Highscore implements Comparable<Highscore>{

    private String name;
    private int score;

    public Highscore(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public Highscore(String highscore) {
        name = highscore.split(", ")[0];
        score = Integer.parseInt(highscore.split(", ")[1]);
    }

    @Override
    public int compareTo(Highscore o) {
        return score - o.getScore();
    }

    @Override
    public String toString() {
        return String.format(name + ":   %06d", score);
    }

    //--------------------------------- Getter and Setter -------------------------------//

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
