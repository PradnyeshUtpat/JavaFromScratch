package ComparableAndComparator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Player implements Comparable<Player> {
    String name;
    int age;
    Player(String name, int age) {
        this.name = name;
        this.age = age;
    }
    @Override
    public int compareTo(Player p) {
        return Integer.compare(this.age,p.age);
    }
}
class PlayerComparator implements Comparator<Player> {
    @Override
    public int compare(Player p1, Player p2) {
        return (p2.name.length() - p1.name.length()==0? p1.name.compareTo(p2.name):p2.name.length()-p1.name.length());
    }
}
public class ComparablePlayground {
    static void main() {
        List<Player> players = new ArrayList<>();
        Player p1 = new Player("Virat", 18);
        Player p2 = new Player("Venkatesh", 19);
        Player p3 = new Player("Tendulkar", 20);
        players.add(p1);
        players.add(p2);
        players.add(p3);
        Collections.sort(players);
        for (Player p : players) {
            System.out.println(p.name);
        }

        players.sort(new PlayerComparator());
        // Collections.sort(players,newPlayerComparator()); both are same
        for (Player p : players) {
            System.out.println(p.name);
        }
    }
}
