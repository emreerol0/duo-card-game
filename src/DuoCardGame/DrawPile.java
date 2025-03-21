package DuoCardGame;

import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class DrawPile implements IDeck{

  private Stack<Card> drawPile;

  public DrawPile() {
    this.drawPile = new Stack<>();
    initDrawPile();
  }

  public DrawPile(Stack<Card> drawPile) {
    this.drawPile = drawPile;
  }

  public void initDrawPile() {
    if (drawPile.isEmpty()) {
      drawPile.addAll(initNumberCards());
      drawPile.addAll(initActionCards());
    }
  }

  @Override
  public Stack<Card> shuffle() {
    Collections.shuffle(drawPile);
    return drawPile;
  }

  @Override
  public boolean isEmpty() {
    return drawPile.size() == 0;
  }

  @Override
  public int size() {
    return drawPile.size();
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
