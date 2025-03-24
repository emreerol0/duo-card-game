package DuoCardGame.Card;

import DuoCardGame.Enum.*;
import DuoCardGame.Player.*;
import DuoCardGame.Manager.TurnManager;
import DuoCardGame.Game.Round;
import DuoCardGame.Deck.DrawPile;

import Exceptions.DrawPileIsEmptyException;

public class WildDrawFourCard extends WildActionCard
{

    // Default constructor
    public WildDrawFourCard() 
    {
        super();
    }
    // Full constructor
    public WildDrawFourCard(Color color) 
    {
        super(color, 50, ActionCardType.WILD_DRAW_FOUR);
    }
    // Copy constructor
    public WildDrawFourCard(WildDrawFourCard wildDrawFourCard) 
    {
        super(wildDrawFourCard);
    }

    @Override
    public String applyNormalEffect(Round round) {
        StringBuilder sb = new StringBuilder();

        // 1. Choose the next color.
        Player currentPlayer = round.getTurnManager().getCurrentPlayer();
        Color chosenColor = chooseNextColor(currentPlayer);
        setChosenColor(chosenColor);
        
        // 2. Next player draws four cards and is skipped.
        TurnManager turnManager = round.getTurnManager();
        DrawPile drawPile = round.getDrawPile();
        Player nextPlayer = turnManager.getNext();
        sb.append(nextPlayer.getName()).append(" drew: ");

        for (int i = 0; i < 4; i++)
        {
            Card drawnCard;
            try 
            {
                drawnCard = drawPile.drawCard();
                nextPlayer.getHand().addCard(drawnCard);
                
                sb.append(drawnCard);
                if (i < 3) {
                    sb.append(", ");
                }
            } catch (DrawPileIsEmptyException e) 
            {

                System.err.println("Draw pile is empty. Cannot draw cards: " + e.getMessage());
            }
        }

        sb.append("New color: ").append(chosenColor.getName());

        // Skip the next player's turn.
        turnManager.advance();

        return sb.toString();
    }

    // Has no starting effect
    @Override
    public String applyStartingEffect(Round round) {
        return "Game can't start with Wild Draw Four. The card will be placed back and a new card will be drawn.";
    }

    @Override
    public boolean isPlayable(Card topCard) {
        return false;
    }
}
