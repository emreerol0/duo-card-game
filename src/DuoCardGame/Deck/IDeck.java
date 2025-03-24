package DuoCardGame.Deck;

import java.util.Stack;

import DuoCardGame.Card.Card;

import Exceptions.EmptyDeckException;

public interface IDeck {
  Stack<Card> getDeck();
  void setDeck(Stack<Card> deck) throws EmptyDeckException;
  Stack<Card> shuffle();
  boolean isEmpty();
  int size();
}
