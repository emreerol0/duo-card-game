package DuoCardGame.Card;

import DuoCardGame.Enum.*;
import DuoCardGame.Game.Round;
import DuoCardGame.Player.Player;;

public class SkipCard extends ActionCard
{
  // Default constructor
  public SkipCard() 
  {
    super();
  }

  // Full constructor
  public SkipCard(Color color) 
  {
    super(color, 20, ActionCardType.SKIP);
  }

  // Copy constructor
  public SkipCard(SkipCard skipCard) 
  {
    super(skipCard);
  }

  @Override
  public String applyNormalEffect(Round round) {
    round.getTurnManager().advance();
    Player currentPlayer = round.getTurnManager().getCurrentPlayer();
    return currentPlayer.getName() + "'s turn is skipped.";
  }

  @Override
  public String applyStartingEffect(Round round) {
    String res = applyNormalEffect(round);
    round.getTurnManager().advance();
    return res;
  }
}
