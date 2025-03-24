package DuoCardGame.Card;

import Exceptions.DrawPileIsEmptyException;
import Exceptions.DrawPileNotEmptyException;
import DuoCardGame.Enum.Color;
import DuoCardGame.Enum.ActionCardType;
import DuoCardGame.Game.Round;
import DuoCardGame.Player.Player;
import DuoCardGame.Deck.DrawPile;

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
  public String applyNormalEffect(Round round) {
    StringBuilder sb = new StringBuilder();

    try 
    {   
        Player nextPlayer = round.getTurnManager().getNext();
        sb.append(nextPlayer.getName()).append(" drew two cards: ");

        DrawPile drawPile = round.getDrawPile();
        for (int i=0; i<2; i++) {
          if (drawPile.isEmpty()) {
            drawPile.replenishDrawPile(round.getDiscardPile());
          }
          
          Card card = drawPile.drawCard();
          nextPlayer.getHand().addCard(card);
          sb.append(card);
          
          if (i != 1) {
            sb.append(", ");
          }
        }

        round.getTurnManager().advance();

    } catch (DrawPileIsEmptyException | DrawPileNotEmptyException e) 
    {
      e.printStackTrace();
    }

    return sb.toString();
  }

  @Override
  public String applyStartingEffect(Round round) {
    String res = applyNormalEffect(round);
    round.getTurnManager().advance();
    return res;
  }
  
}
