package DuoCardGame;

import java.util.Collections;
import java.util.Stack;

import Exceptions.EmptyDeckException;

public class Deck implements IDeck {

  private Stack<Card> pile;

  public Deck() {
    this.pile = new Stack<>();
  }

  public Deck(Stack<Card> pile) {
    this.pile = pile;
  }

  @Override
  public Stack<Card> getDeck() {
    return pile;
  }

  @Override 
  public void setDeck(Stack<Card> deck) throws EmptyDeckException {
    if (!deck.isEmpty()) {
      this.pile = deck;
    } else {
      throw new EmptyDeckException();
    }
  }

  @Override
  public Stack<Card> shuffle() {
    Collections.shuffle(pile);
    return pile;
  }

  @Override
  public boolean isEmpty() {
    return pile.size() == 0;
  }

  @Override
  public int size() {
    return pile.size();
  }

}
