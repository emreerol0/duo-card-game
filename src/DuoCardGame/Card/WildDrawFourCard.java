package DuoCardGame.Card;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import DuoCardGame.Enum.*;
import DuoCardGame.Player.*;
import DuoCardGame.Manager.TurnManager;
import DuoCardGame.Game.Round;
import DuoCardGame.Deck.DrawPile;

import Exceptions.DrawPileIsEmptyException;

public class WildDrawFourCard extends ActionCard
{

    private Color chosenColor;

    // Default constructor
    public WildDrawFourCard() 
    {
        super();
        this.chosenColor = null;
    }
    // Full constructor
    public WildDrawFourCard(Color color) 
    {
        super(color, 50, ActionCardType.WILD_DRAW_FOUR);
        this.chosenColor = null;
    }
    // Copy constructor
    public WildDrawFourCard(WildDrawFourCard wildDrawFourCard) 
    {
        super(wildDrawFourCard);
        this.chosenColor = wildDrawFourCard.getChosenColor();
    }

    @Override
    public String applyNormalEffect(Round round) {
        StringBuilder sb = new StringBuilder();
        // 1. Choose the next color.
        Player currentPlayer = round.getTurnManager().getCurrentPlayer(); // Hypothetical accessor.
        Hand playerHand = currentPlayer.getHand();
        
        // Count occurrences of each valid color.
        Map<Color, Integer> colorCount = new HashMap<>();
        for (Color color : Color.getColors()) 
        {
            colorCount.put(color, 0);
        }
        // Assumes Hand provides getCards() that returns a List<Card>
        for (Card card : playerHand.getCards()) 
        {
            if (card.getColor() != Color.NONE) 
            {
                colorCount.put(card.getColor(), colorCount.get(card.getColor()) + 1);
            }
        }
        
        int maxCount = -1;
        ArrayList<Color> topColors = new ArrayList<>();
        for (Map.Entry<Color, Integer> entry : colorCount.entrySet()) 
        {
            int count = entry.getValue();
            if (count > maxCount) 
            {
                maxCount = count;
                topColors.clear();
                topColors.add(entry.getKey());
            } else if (count == maxCount) 
            {
                topColors.add(entry.getKey());
            }
        }
        
        // Choose one of the top colors randomly in case of a tie.
        Color chosenColor;
        if (topColors.size() == 1) 
        {
            chosenColor = topColors.get(0);
        } else 
        {
            int randomIndex = new Random().nextInt(topColors.size());
            chosenColor = topColors.get(randomIndex);
        }
        
        // Update the current color in the game.
        setChosenColor(chosenColor);
        
        // 2. Next player draws four cards and is skipped.
        TurnManager turnManager = round.getTurnManager();
        DrawPile drawPile = round.getDrawPile();  // Hypothetical accessor.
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
    public Color getColor() {
        return this.chosenColor != null ? this.chosenColor : super.getColor();
    }

    public Color getChosenColor() {
        return this.chosenColor;
    }

    public void setChosenColor(Color chosenColor) {
        this.chosenColor = chosenColor;
    }
    
}
