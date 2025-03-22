package DuoCardGame;

import java.util.Stack;

import Exceptions.EmptyDeckException;

public interface IDeck {
  Stack<Card> getDeck();
  void setDeck(Stack<Card> deck) throws EmptyDeckException;
  Stack<Card> shuffle();
  boolean isEmpty();
  int size();
}
