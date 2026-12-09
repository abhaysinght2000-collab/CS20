
//Program MySavings2.java
//November 30, 2026
//Program helps user with their banking



package mastery;

import java.util.Scanner;

public class MySavings2 {

    public static class PiggyBank {
        private int totalCents;

        public PiggyBank() {
            totalCents = 0;
        }

        public void addCoin(int cents) {
            totalCents += cents;
        }

        public void takeMoney() {
            totalCents = 0;
            System.out.println("The bank is empty!");
        }

        public double getTotal() {
            return totalCents / 100.0;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PiggyBank bank = new PiggyBank();
        int option = -1;

        while (option != 0) {
            System.out.println("\n1. Show total in bank.");
            System.out.println("2. Add a penny.");
            System.out.println("3. Add a nickel.");
            System.out.println("4. Add a dime.");
            System.out.println("5. Add a quarter.");
            System.out.println("6. Take money out of bank.");
            System.out.println("Enter 0 to quit");
            System.out.print("Enter your choice: ");

            option = input.nextInt();

            switch (option) {
                case 1:
                    System.out.printf("Total in bank: $%.2f%n", bank.getTotal());
                    break;
                case 2:
                    bank.addCoin(1);
                    break;
                case 3:
                    bank.addCoin(5);
                    break;
                case 4:
                    bank.addCoin(10);
                    break;
                case 5:
                    bank.addCoin(25);
                    break;
                case 6:
                    bank.takeMoney();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }

        input.close();
    }
}
/**
 * 1. Show total in bank.
2. Add a penny.
3. Add a nickel.
4. Add a dime.
5. Add a quarter.
6. Take money out of bank.
Enter 0 to quit
Enter your choice: 5

1. Show total in bank.
2. Add a penny.
3. Add a nickel.
4. Add a dime.
5. Add a quarter.
6. Take money out of bank.
Enter 0 to quit
Enter your choice: 4

1. Show total in bank.
2. Add a penny.
3. Add a nickel.
4. Add a dime.
5. Add a quarter.
6. Take money out of bank.
Enter 0 to quit
Enter your choice: 1
Total in bank: $0.35

*/
	


