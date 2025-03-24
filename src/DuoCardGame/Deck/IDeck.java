package DuoCardGame.Deck;

import java.util.Stack;

import DuoCardGame.Card.Card;
import Exceptions.DeckIsEmptyException;

public interface IDeck {
  Stack<Card> getDeck();
  Stack<Card> shuffle();
  boolean isEmpty();
  int size();
  Card drawRandomCard() throws DeckIsEmptyException;
}
