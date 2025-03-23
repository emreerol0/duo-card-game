package DuoCardGame;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class WildCard extends ActionCard{

    // Default constructor
    public WildCard() {
        super();
    }
    // Full constructor
    public WildCard(Color color) {
        super(color, 50, ActionCardType.WILD);

    }
    // Copy constructor
    public WildCard(WildCard wildCard) {
        super(wildCard);
    } 

    @Override
    public void applyEffect(Round round) {
        // Get the current player from the game engine.
        Player currentPlayer = round.getCurrentPlayer(); // Assumed accessor
        
        // Get the player's hand.
        Hand playerHand = currentPlayer.getHand();
        
        // Count the frequency of each valid color (ignoring Color.NONE).
        Map<Color, Integer> colorCount = new HashMap<>();
        for (Color color : Color.getColors()) {
            colorCount.put(color, 0);
        }
        
        // Assumes Hand has a getCards() method that returns List<Card>
        for (Card card : playerHand.getCards()) {
            if (card.getColor() != Color.NONE) {
                colorCount.put(card.getColor(), colorCount.get(card.getColor()) + 1);
            }
        }
        
        // Find the color(s) with the maximum count.
        int maxCount = -1;
        ArrayList<Color> topColors = new ArrayList<>();
        for (Map.Entry<Color, Integer> entry : colorCount.entrySet()) {
            int count = entry.getValue();
            if (count > maxCount) {
                maxCount = count;
                topColors.clear();
                topColors.add(entry.getKey());
            } else if (count == maxCount) {
                topColors.add(entry.getKey());
            }
        }
        
        // If there is a tie, choose randomly.
        Color chosenColor;
        if (topColors.size() == 1) {
            chosenColor = topColors.get(0);
        } else {
            int randomIndex = new Random().nextInt(topColors.size());
            chosenColor = topColors.get(randomIndex);
        }
        
        // Update the game state with the chosen color.
        round.setCurrentColor(chosenColor);
    }
    
    /**
     * A Wild card is always playable regardless of the top card.
     */
    @Override
    public boolean isPlayable(Card topCard) {
        return true;
    }
    }