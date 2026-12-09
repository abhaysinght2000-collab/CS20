//Program cards21.java
//November 30, 2026
//Basic version of black jack game




package cards21;


import java.util.Scanner;

/**
 * GameOf21 client application.
 */
public class Cards21 {

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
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
}

/**
Your hand: 8, 7 (Total: 15)
Do you want a third card (y/n)? y
Your hand: 8, 7, 5 (Total: 20)
Computer hand: 9, 6, 4 (Total: 19)
You win!

Play again (y/n)? y


*/

