package DuoCardGame;

import java.util.Collections;
import java.util.Stack;

import Exceptions.EmptyDeckException;

public class Deck implements IDeck {

  private Stack<Card> deck;

  public Deck() {
    this.deck = new Stack<>();
  }

  public Deck(Stack<Card> deck) {
    this.deck = deck;
  }

  @Override
  public Stack<Card> getDeck() {
    return deck;
  }

  @Override 
  public void setDeck(Stack<Card> deck) throws EmptyDeckException {
    if (!deck.isEmpty()) {
      this.deck = deck;
    } else {
      throw new EmptyDeckException();
    }
  }

  @Override
  public Stack<Card> shuffle() {
    Collections.shuffle(deck);
    return deck;
  }

  @Override
  public boolean isEmpty() {
    return deck.size() == 0;
  }

  @Override
  public int size() {
    return deck.size();
  }

}
