package DuoCardGame.Deck;

import java.util.Stack;

import DuoCardGame.Card.*;
import DuoCardGame.Enum.Color;

import Exceptions.DeckIsEmptyException;
import Exceptions.EmptyDeckException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Deck {
    private Stack<Card> deck;

    /**
     * Constructs a new Deck and initializes it with 109 cards.
     */
    public Deck() {
        this.deck = new Stack<>();
        initDeck();
    }

    /**
     * Copy constructor
     */
    public Deck(Stack<Card> deck) {
        this.deck = new Stack<>();
        this.deck.addAll(deck);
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
        List<Color> colors = Color.getColors();

        // Add Number Cards: one 0 and two of each 1-9 per color.
        for (Color color : colors) {
            // One 0 card
            tempList.add(new NumberCard(color, 0));
            // Two cards for each number 1 to 9
            for (int num = 1; num <= 9; num++) {
                tempList.add(new NumberCard(color, num));
                tempList.add(new NumberCard(color, num));
            }

            for (int i = 0; i < 2; i++) {
                // Draw Two (2 per color, score = 20)
                tempList.add(new DrawTwoCard(color));
                // Reverse (2 per color, score = 20)
                tempList.add(new ReverseCard(color));
                // Skip (2 per color, score = 20)
                tempList.add(new SkipCard(color));
            }

            // Wild (1 per color, score = 50)
            tempList.add(new WildCard(color));
            // Wild Draw Four (1 per color, score = 50)
            tempList.add(new WildDrawFourCard(color));
        }

        // Shuffle Hands (1 card, score = 40); use Color.NONE as it is not tied to a specific color.
        tempList.add(new ShuffleHandsCard(Color.NONE));
      
        // Add all the cards from tempList to the deck.
        deck.addAll(tempList);
    }

    /**
     * Shuffles the deck.
     */
    public Stack<Card> shuffle() {
        Collections.shuffle(deck);
        return deck;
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

    public Card drawRandomCard() throws DeckIsEmptyException {
        if (isEmpty()) {
            throw new DeckIsEmptyException("Deck is empty. Cannot draw a card.");
        }
        
        Stack<Card> deck = getDeck();
        Random random = new Random();
        int randomNumber = random.nextInt(getDeck().size());

        return deck.remove(randomNumber);
    }

}
