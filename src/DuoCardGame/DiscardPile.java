package DuoCardGame;

import java.util.Collections;
import java.util.Stack;

public class DiscardPile implements IDeck{
  
  private Stack<Card> discardPile;

  public DiscardPile() {
    this.discardPile = new Stack<>();
  }

  public DiscardPile(Stack<Card> discardPile) {
    this.discardPile = discardPile;
  }

  @Override
  public Stack<Card> shuffle() {
    Collections.shuffle(discardPile);
    return discardPile;
  }

  @Override
  public boolean isEmpty() {
    return discardPile.size() == 0;
  }

  @Override
  public int size() {
    return discardPile.size();
  }


}
