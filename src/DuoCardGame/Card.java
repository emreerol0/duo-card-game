package DuoCardGame;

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

  //Abstract Methods
  public abstract boolean isPlayable(Card topCard);
  
public boolean isWild() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'isWild'");
}

  @Override
    public String toString() {
        return getColor() + " " + getScore();
    }
}
