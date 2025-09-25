import java.util.Random;

public class Fiendeklassen {
    // Vars
    String name;
    int hp;
    int attack;
    int level;

    // Random Generator
    static Random randomGenerator = new Random();

    Fiendeklassen() {
        hp = randomGenerator.nextInt(8, 140) + 20 * level;
        name = "Goblin";

    }

    Fiendeklassen(int level) {
        this.level = level;
        hp = randomGenerator.nextInt(8, 140) + 20 * level;
    }
}
