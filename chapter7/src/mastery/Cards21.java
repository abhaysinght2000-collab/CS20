package mastery;


import java.util.Scanner;

/**
 * GameOf21 client application.
 */
public class Cards21 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String playAgain = "y";
        String choice;

        while (playAgain.equals("y")) {
            DealCards player = new DealCards();
            DealCards computer = new DealCards();

            System.out.println("\nYour hand: " + player);
            System.out.print("Do you want a third card (y/n)? ");
            choice = input.next();

            if (choice.equals("y")) {
                player.hit();
                System.out.println("Your hand: " + player);
            }

            if (computer.getScore() < 16) {
                computer.hit();
            }

            System.out.println("Computer hand: " + computer);

            if (player.getScore() > 21) {
                System.out.println("You went over 21. Computer wins!");
            } else if (computer.getScore() > 21) {
                System.out.println("Computer went over 21. You win!");
            } else if (player.getScore() > computer.getScore()) {
                System.out.println("You win!");
            } else if (computer.getScore() > player.getScore()) {
                System.out.println("Computer wins!");
            } else {
                System.out.println("It's a tie!");
            }

            System.out.print("\nPlay again (y/n)? ");
            playAgain = input.next();
        }
    }
}

