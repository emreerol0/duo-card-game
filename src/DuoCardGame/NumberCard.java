package DuoCardGame;

public class NumberCard extends Card {
  private int cardValue;

  public NumberCard() {
    super(Color.NONE, 0);
    this.cardValue = 0;
  }

  public NumberCard(Color color, int cardValue) {
    super(color, cardValue);
    this.cardValue = cardValue;
  }

  // Card içinde bu olmalı mı bilemedim
  @Override
  public boolean isPlayable(Card topCard) {
    return false;
  }

  public int getCardValue() {
    return cardValue;
  }
  
}
