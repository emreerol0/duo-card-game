package DuoCardGame;

import Exceptions.DrawPileIsEmptyException;

public class DrawTwoCard extends ActionCard
{
  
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
    Player nextPlayer = round.getTurnManager().getNext();
    try 
    {
        nextPlayer.getHand().addCard(round.getDrawPile().drawCard());
        nextPlayer.getHand().addCard(round.getDrawPile().drawCard());
        round.getTurnManager().skipTurn();
    } catch (DrawPileIsEmptyException e) 
    {
        System.err.println("Draw pile is empty. Cannot draw cards: " + e.getMessage());
    }
    
  }
  
}
