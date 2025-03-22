package DuoCardGame;

import java.util.Stack;

public class DiscardPile extends Deck{
  public DiscardPile() {
    super();
  }

  public DiscardPile(Stack<Card> discardPile) {
    super(discardPile);
  }
}
