import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Random randomGenerator = new Random();
    static Scanner myScanner = new Scanner(System.in);

    public static void main(String[] args) {

        welcomeScreen(); //


        var Fiendeklassen = new Fiendeklassen(10); // Enemy
        System.out.println(Fiendeklassen.hp + " HP " + Fiendeklassen.level + " Level ");

        var Spelklass = new Spelklass(); // Player
        System.out.println(Spelklass.name + " " + Spelklass.hp);

//        int[] hpArray = Attack(Fiendeklassen.hp, Spelklass.hp);
//        System.out.println("New Hp of player is " + hpArray[1]);
//        hp[1] = hpArray[1];
//        System.out.println(hp[1]);

        int[] hp = {Fiendeklassen.hp, Spelklass.hp};


        System.out.println("Do you want to attack? y or n");
        String answer = myScanner.nextLine();
        if (answer == "y") {
            // Game loop
            gameLoop(hp);
        } else {
            System.out.println("The monster attacks, and you attack back");
            gameLoop(hp);
        }

    }

    static void gameLoop(int[] hp) {
        while (hp[0] > 0 && hp[1] > 0) {
            int[] hpArray = Attack(hp[0], hp[1]);
            System.out.println("New Hp of player is " + hpArray[1]);
            System.out.println("New Hp of enemy is " + hpArray[0]);
            myScanner.nextLine();

            if (hpArray[0] <= 0) {
                System.out.println("You won");
                break;
            } else if (hpArray[1] <= 0) {
                System.out.println("Enemy won");
                break;
            } else {
                System.out.println("The fight continues");
            }

            // Update hp for next round
            hp = hpArray;
        }
    }


    // Method for welcome screen
    static void welcomeScreen() {
        System.out.println("Welcome to Basher!!!");
        System.out.println("Press enter to continue");
        myScanner.nextLine();
    }

    static int[] Attack(int attackerHP, int playerHp) {
        int damage = randomGenerator.nextInt(20, 80);


        int newPlayerHp = playerHp - damage;
        int newAttackerHp = attackerHP - damage;

        System.out.println("Player deals " + damage + " towards enemy, the enemy now has " + newAttackerHp);
        System.out.println("Enemy deals " + damage + " towards player, the enemy now has " + newAttackerHp);

        int[] returnArray = {newAttackerHp, newPlayerHp};
        return returnArray;
    }
}