package mastery;

import java.util.Random;

public class Card {
    private int cardType;
    private static Random rand = new Random();

    /**
     * Constructor deals a random card from 1 to 13.
     */
    public Card() {
        cardType = rand.nextInt(13) + 1;
    }

    public int getcardType() {
        return cardType;
    }

    /**
     * Returns the base point value (Ace defaults to 11, face cards to 10).
     */
    public int getValue() {
        if (cardType == 1) {
            return 11;
        } else if (cardType >= 11) {
            return 10;
        } else {
            return cardType;
        }
    }

    /**
     * Returns the readable name of the card.
     */
    public String toString() {
        String cardString;

        if (cardType == 1) {
            cardString = "Ace";
        } else if (cardType == 11) {
            cardString = "Jack";
        } else if (cardType == 12) {
            cardString = "Queen";
        } else if (cardType == 13) {
            cardString = "King";
        } else {
            cardString = "" + cardType;
        }
        return(cardString);
        
    }
}
