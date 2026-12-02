package mastery;

public class PiggyBank {
    private int pennies;
    private int nickels;
    private int dimes;
    private int quarters;

    /**
     * constructor
     * pre: none
     * post: A PiggyBank object has been created. 
     * Coin counts are initialized to 0.
     */
    public PiggyBank() {
        pennies = 0;
        nickels = 0;
        dimes = 0;
        quarters = 0;
    }

    /**
     * Adds pennies to the piggy bank.
     * pre: numPennies >= 0
     * post: pennies has been incremented by numPennies.
     */
    public void addPennies(int numPennies) {
        pennies += numPennies;
    }

    /**
     * Adds nickels to the piggy bank.
     * pre: numNickels >= 0
     * post: nickels has been incremented by numNickels.
     */
    public void addNickels(int numNickels) {
        nickels += numNickels;
    }

    /**
     * Adds dimes to the piggy bank.
     * pre: numDimes >= 0
     * post: dimes has been incremented by numDimes.
     */
    public void addDimes(int numDimes) {
        dimes += numDimes;
    }

    /**
     * Adds quarters to the piggy bank.
     * pre: numQuarters >= 0
     * post: quarters has been incremented by numQuarters.
     */
    public void addQuarters(int numQuarters) {
        quarters += numQuarters;
    }

    /**
     * Removes all coins from the piggy bank.
     * pre: none
     * post: All coin counts have been reset to 0.
     */
    public void emptyBank() {
        pennies = 0;
        nickels = 0;
        dimes = 0;
        quarters = 0;
    }

    /**
     * Calculates and returns the total value of coins in the bank.
     * pre: none
     * post: The total dollar amount in the piggy bank has been returned.
     */
    public double getTotal() {
        double total;
        total = (pennies * 0.01) + (nickels * 0.05) + (dimes * 0.10) + (quarters * 0.25);
        return total;
    }
}

}
