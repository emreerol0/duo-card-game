package DuoCardGame.Card;

import DuoCardGame.Enum.*;
import DuoCardGame.Game.Round;

public class WildCard extends WildActionCard
{
    // Default constructor
    public WildCard() 
    {
        super();
    }
    // Full constructor
    public WildCard(Color color) 
    {
        super(color, 50, ActionCardType.WILD);
    }
    // Copy constructor
    public WildCard(WildCard wildCard)
    {
        super(wildCard);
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
}