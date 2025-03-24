package DuoCardGame.Card;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import DuoCardGame.Enum.*;
import DuoCardGame.Game.Round;
import DuoCardGame.Player.Player;

public class WildCard extends ActionCard
{

    private Color chosenColor;

    // Default constructor
    public WildCard() 
    {
        super();
        this.chosenColor = null;
    }
    // Full constructor
    public WildCard(Color color) 
    {
        super(color, 50, ActionCardType.WILD);
        this.chosenColor = null;
    }
    // Copy constructor
    public WildCard(WildCard wildCard)
    {
        super(wildCard);
        this.chosenColor = wildCard.getChosenColor();
    } 

    @Override
    public String applyNormalEffect(Round round) {
        Color chosenColor = chooseNextColor(round.getTurnManager().getCurrentPlayer());
        setChosenColor(chosenColor);
        return "New selected color: " + chosenColor.getName();
    }

    @Override
    public String applyStartingEffect(Round round) {
        round.getTurnManager().advance();
        return applyNormalEffect(round);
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

    private Color chooseNextColor(Player player) 
    {
        Map<Color, Integer> colorCount = new HashMap<>();
        // Initialize counts for all valid colors.
        for (Color color : Color.getColors()) 
        {
            colorCount.put(color, 0);
        }
        // Assumes that Hand has a getCards() method returning an ArrayList<Card>.
        for (Card card : player.getHand().getCards()) 
        {
            if (card.getColor() != Color.NONE) 
            {
                colorCount.put(card.getColor(), colorCount.get(card.getColor()) + 1);
            }
        }
        
        int maxCount = -1;
        ArrayList<Color> topColors = new ArrayList<>();
        for (Map.Entry<Color, Integer> entry : colorCount.entrySet()) {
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
        
        // Return the unique top color, or choose randomly if there is a tie.
        if (topColors.size() == 1)
        {
            return topColors.get(0);
        } else 
        {
            int randomIndex = new Random().nextInt(topColors.size());
            return topColors.get(randomIndex);
        }
    }
}