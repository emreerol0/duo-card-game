package DuoCardGame;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class WildDrawFourCard extends ActionCard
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
    public void applyEffect(Round round) 
    {
        // 1. Choose the next color.
        Player currentPlayer = round.getCurrentPlayer(); // Hypothetical accessor.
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
        round.setCurrentColor(chosenColor);
        
        // 2. Next player draws four cards and is skipped.
        TurnManager turnManager = round.getTurnManager();
        DrawPile drawPile = round.getDrawPile();  // Hypothetical accessor.
        Player nextPlayer = turnManager.getNext();
        for (int i = 0; i < 4; i++)
         {
            Card drawnCard = drawPile.drawCard();
            // You might wish to validate the drawn card if needed.
            nextPlayer.getHand().addCard(drawnCard);
        }
        // Skip the next player's turn.
        turnManager.skipTurn();
    }  
}
