package DuoCardGame;

public class NumberCard extends Card {
  private Integer cardValue;

  public NumberCard() 
  {
    super(Color.NONE, 0);
    this.cardValue = 0;
  }

  public NumberCard(Color color, int cardScore) 
  {
    super(color, cardScore);
    this.cardValue = cardScore;
  }

  // Card içinde bu olmalı mı bilemedim
  @Override
  public boolean isPlayable(Card topCard) 
  {
    if (topCard instanceof NumberCard) 
    {
      NumberCard topNumberCard = (NumberCard) topCard;
      return topNumberCard.getColor() == this.getColor() || topNumberCard.getCardValue() == this.getCardValue();
    }
    else return false;
  }

  public int getCardValue() 
  {
    return cardValue;
  }
  
}
