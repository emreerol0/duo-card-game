package DuoCardGame.Card;

import DuoCardGame.Enum.Color;

public abstract class Card {
  private final Color color;
  private final Integer cardScore;
  private Boolean isCardValid = false;

  //Default Constructor
  public Card() 
  {
    this.color = Color.NONE;
    this.cardScore = 0;
  }
  //Full Constructor
  public Card(Color color, int cardScore) 
  {
    this.color = color;
    this.cardScore = cardScore;
    this.isCardValid = true;
  }

  //Copy Constructor
  public Card(Card card) 
  {
    this.color = card.color;
    this.cardScore = card.cardScore;
    this.isCardValid = card.isCardValid;
  }

  //Getters and Setters
  public Color getColor() 
  {
    return color;
  }

  public int getCardScore() 
  {
    return cardScore;
  }

  public Boolean getIsCardValid() {
      return isCardValid;
  }

  public Boolean isNumberCard() 
  {
    return this instanceof NumberCard;
  }

  public Boolean isActionCard() 
  {
    return this instanceof ActionCard;
  }

  //Abstract Methods
  public abstract boolean isPlayable(Card topCard);
}
