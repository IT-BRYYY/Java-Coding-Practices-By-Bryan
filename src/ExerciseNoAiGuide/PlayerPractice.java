package ExerciseNoAiGuide;
import java.util.Arrays;

class Player implements Comparable<Player> {
    private String name;
    private int score;

    public Player(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getName(){
        return name;
    }
    public int getScore(){
        return score;
    }

    @Override
    public int compareTo(Player other) {
        return Integer.compare(score, other.score);
    }
}
class PlayerPractice {
    public static void main(String[]args){
        Player [] players = {
            new Player("Ben", 80),
                new Player ("Ana", 50),
                new Player ("Carl", 50)

        };
        Player best = players [0];
        for(Player p : players){
            if(p.compareTo(best) > 0){
                best = p;
            }
        }
        System.out.println("Top player: " + best.getName());

        Arrays.sort(players);

        for(Player p : players) {
            System.out.println(p.getName()+ " " + p.getScore());
        }
    }
}