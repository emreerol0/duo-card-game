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

  @Override
  public void applyNormalEffect(Round round) {
    Player nextPlayer = round.getTurnManager().getNext();
    try 
    {   
        DrawPile drawPile = round.getDrawPile();
        
        for (int i=0; i<2; i++) {
          if (drawPile.isEmpty()) {
            drawPile.replenishDrawPile(round.getDiscardPile());
          }

          nextPlayer.getHand().addCard(drawPile.drawCard());
        }

        round.getTurnManager().advance();
    } catch (DrawPileIsEmptyException e) 
    {
        System.err.println("Draw pile is empty. Cannot draw cards: " + e.getMessage());
    }
  }

  @Override
  public void applyStartingEffect(Round round) {
    round.getTurnManager().advance();
    applyNormalEffect(round);
  }
  
}
