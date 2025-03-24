package DuoCardGame.Card;

import DuoCardGame.Enum.*;
import DuoCardGame.Game.Round;

public class ReverseCard extends ActionCard
{

  // Default constructor
  public ReverseCard() {
    super();
  }

  public ReverseCard(Color color) {
    super(color, 20, ActionCardType.REVERSE);
  }

  // Copy constructor
  public ReverseCard(ReverseCard reverseCard) {
    super(reverseCard);
  }

  @Override
  public String applyNormalEffect(Round round) {
    round.getTurnManager().reverseDirection();
    return "Direction is reversed.";
  }

  @Override
  public String applyStartingEffect(Round round) {
    round.getTurnManager().advance();
    return applyNormalEffect(round);
  }
}
