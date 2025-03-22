package DuoCardGame;

public class DrawTwoCard extends ActionCard{
  
  // Default constructor
  public DrawTwoCard() 
  {
    super();
  }
  // Full constructor
  public DrawTwoCard(Color color) 
  { 
    super(color, 20, ActionCardType.DRAW_TWO);
  }

  // Copy constructor
  public DrawTwoCard(DrawTwoCard drawTwoCard) 
  {
    super(drawTwoCard);
  }

  // Methods
  @Override
  public void applyEffect(Round round) 
  {
    Player nextPlayer = round..getTurnManager().getNext();
    nextPlayer.getHand().drawCard(round.getDrawPile().getTopCard());
    nextPlayer.getHand().drawCard(round.getDrawPile().getTopCard());
    
  }
  
}
