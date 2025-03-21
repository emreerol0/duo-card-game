package DuoCardGame;

import java.util.Collections;
import java.util.List;
import java.util.Stack;

import Exceptions.DrawPileNotEmptyException;

public class Deck {
  private Stack<Card> drawPile;
  private Stack<Card> discardPile;

  public Deck() {
    this.drawPile = new Stack<>();
    this.discardPile = new Stack<>();

    initDeck();
  }

  public Deck(Stack<Card> drawPile, Stack<Card> discardPile) {
    this.drawPile = drawPile;
    this.discardPile = discardPile;
  }

  public void initDeck() {
    if (drawPile.isEmpty()) {
      drawPile.addAll(initNumberCards());
      drawPile.addAll(initActionCards());
    }
  }

  public Stack<Card> shuffle(Stack<Card> deck) {
    Collections.shuffle(deck);
    return deck;
  }

  public Card drawCard() {
    return drawPile.pop();
  }

  public void addToDiscardPile(Card card) {
    discardPile.push(card);
  }

  // shuffle the discard pile and use it as the draw pile
  // empty the discard pile
  public void replenishDrawPile() throws DrawPileNotEmptyException {
    // bu kontrol içerde mi yoksa dışarda mı yapılmalı
    if (isDrawPileEmpty()) {
      drawPile = shuffle(discardPile);
      discardPile = new Stack<>();
    } else {
      throw new DrawPileNotEmptyException("Can't replenish draw pile because it is not empty.");
    }
  }

  private boolean isDrawPileEmpty() {
    return drawPile.size() == 0;
  }

  private Stack<Card> initNumberCards() {
    Stack<Card> numberCards = new Stack<>();
    List<Color> colors = Color.getColors();

    // Each color has one "0" card and two of each other number (1-9)
    for (Color color: colors) {
      numberCards.add(new NumberCard(color, 0));
      for (int i=0; i<=9; i++) {
        numberCards.add(new NumberCard(color, i));
        numberCards.add(new NumberCard(color, i));
      }
    }

    return numberCards;
  }

  // başka private bir method oluşturup (addNTimes) o şekilde ekletmek daha mı iyi olur bilemedim 
  // böyle yaparsak çok fazla for olur gibi geldi sadece
  private Stack<Card> initActionCards() {
    Stack<Card> actionCards = new Stack<>();
    List<Color> colors = Color.getColors();

    // 2 action cards per color
    for (Color color: colors) {
      actionCards.add(new DrawTwoCard(color));
      actionCards.add(new DrawTwoCard(color));

      actionCards.add(new ReverseCard(color));
      actionCards.add(new ReverseCard(color));

      actionCards.add(new SkipCard(color));
      actionCards.add(new SkipCard(color));

      actionCards.add(new WildCard(color));

      actionCards.add(new WildDrawFour(color));
    }

    // only one shuffle hands card with no color
    actionCards.add(new ShuffleHandsCard());

    return actionCards;
  }
}
