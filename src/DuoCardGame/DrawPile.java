package DuoCardGame;

import java.util.List;
import java.util.Stack;

import Exceptions.DrawPileNotEmptyException;
import Exceptions.EmptyDeckException;

public class DrawPile extends Deck {

  public DrawPile() {
    super();
  }

  public DrawPile(Stack<Card> drawPile) {
    super(drawPile);
  }

  // shuffle the discard pile and use it as the draw pile
  // empty the discard pile
  public void replenishDrawPile(IDeck discardPile) throws DrawPileNotEmptyException {
    // bu kontrol içerde mi yoksa dışarda mı yapılmalı
    try {
      if (isEmpty()) {
        setDeck(discardPile.shuffle());
        discardPile.setDeck(new Stack<Card>());;
      } else {
        throw new DrawPileNotEmptyException("Can't replenish draw pile because it is not empty.");
      }
    } catch (EmptyDeckException e) {
      e.printStackTrace(); 
    }
  }

  public Card drawCard() {
    return getDeck().pop();
  }

  public Card drawRandomCard() {
    throw new UnsupportedOperationException("Not implemented");
  }
}
