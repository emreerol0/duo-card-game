package DuoCardGame;

import java.util.Stack;

import Exceptions.EmptyDeckException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    private Stack<Card> deck;

    /**
     * Constructs a new Deck and initializes it with 109 cards.
     */
    public Deck() {
        deck = new Stack<>();
        initDeck();
    }

    /**
     * Returns the underlying stack of cards.
     *
     * @return the deck as a Stack<Card>
     */
    public Stack<Card> getDeck() {
        return deck;
    }

    /**
     * Sets the deck to the provided Stack of cards.
     *
     * @param deck the new deck
     */
  public void setDeck(Stack<Card> deck) throws EmptyDeckException {

    if (!deck.isEmpty()) {

      this.deck = deck;

    } else {

      throw new EmptyDeckException();

    }

  }

    /**
     * Initializes the deck with 109 cards based on the game rules.
     */
    public void initDeck() {
        // Clear the deck first
        deck.clear();
        
        List<Card> tempList = new ArrayList<>();
        Color[] colors = { Color.BLUE, Color.GREEN, Color.RED, Color.YELLOW };

        // Add Number Cards: one 0 and two of each 1-9 per color.
        for (Color color : colors) {
            // One 0 card
            tempList.add(new NumberCard(color, 0));
            // Two cards for each number 1 to 9
            for (int num = 1; num <= 9; num++) {
                tempList.add(new NumberCard(color, num));
                tempList.add(new NumberCard(color, num));
            }
        }

        // Add Action Cards:
        // Draw Two (2 per color, score = 20)
        for (Color color : colors) {
            for (int i = 0; i < 2; i++) {
                tempList.add(new DrawTwoCard(color));
            }
        }
        
        // Reverse (2 per color, score = 20)
        for (Color color : colors) {
            for (int i = 0; i < 2; i++) {
                tempList.add(new ReverseCard(color));
            }
        }
        
        // Skip (2 per color, score = 20)
        for (Color color : colors) {
            for (int i = 0; i < 2; i++) {
                tempList.add(new SkipCard(color));
            }
        }
        
        // Wild (1 per color, score = 50)
        for (Color color : colors) {
            tempList.add(new WildCard(color));
        }
        
        // Wild Draw Four (1 per color, score = 50)
        for (Color color : colors) {
            tempList.add(new WildDrawFourCard(color));
        }
        
        // Shuffle Hands (1 card, score = 40); use Color.NONE as it is not tied to a specific color.
        tempList.add(new ShuffleHandsCard());
        
        // Add all the cards from tempList to the deck.
        deck.addAll(tempList);
    }

    /**
     * Shuffles the deck.
     */
    public void shuffle() {
        List<Card> tempList = new ArrayList<>(deck);
        Collections.shuffle(tempList);
        deck.clear();
        deck.addAll(tempList);
    }

    /**
     * Checks if the deck is empty.
     *
     * @return true if the deck is empty; false otherwise
     */
    public boolean isEmpty() {
        return deck.isEmpty();
    }

    /**
     * Returns the number of cards currently in the deck.
     *
     * @return the size of the deck
     */
    public int size() {
        return deck.size();
    }
}
