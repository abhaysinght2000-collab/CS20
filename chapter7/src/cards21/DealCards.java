package cards21;

	/**
	 * Hand class.
	 */
	public class DealCards {
	    private Card card1, card2, card3;
	    private int score;
	    private int numCards;
	

	    /**
	     A Hand object created with two dealt cards.
	     */
	    public DealCards() {
	        card1 = new Card();
	        card2 = new Card();
	        numCards = 2;
	        score = card1.getValue() + card2.getValue();

	        if (score > 21) {
	            score -= 10;
	        }
	    }

	    /**
	     Deals a third card to the hand.
	     Hand currently has two cards.
	     A third card is added and score is updated.
	     */
	    public void hit() {
	        card3 = new Card();
	        numCards = 3;
	        score += card3.getValue();

	        if (score > 21 && card3.toString().equals("Ace")) {
	            score -= 10;
	        }
	    }

	    /**
	     * Returns the current score of the hand.
	 
	     post: The hand's point total has been returned.
	     */
	    public int getScore() {
	        return(score);
	    }

	    /**
	     * Returns a String that represents the Hand object.
	 
	     * post: A string listing the cards and total has been returned.
	     */
	    public String toString() {
	        String DealString;

	        if (numCards == 2) {
	            DealString = card1 + ", " + card2 + " (Total: " + score + ")";
	        } else {
	            DealString = card1 + ", " + card2 + ", " + card3 + " (Total: " + score + ")";
	        }
	        return(DealString);
	    }
	}



