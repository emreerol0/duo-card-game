package DuoCardGame.Card;

import DuoCardGame.Enum.ActionCardType;
import DuoCardGame.Enum.Color;
import DuoCardGame.Game.Round;

public abstract class ActionCard extends Card
{

  private final ActionCardType type;

  //Default Constructor
  public ActionCard() 
  {
    super(Color.NONE, 0);
    this.type = ActionCardType.DEFAULT;
  }

  //Full Constructor
  public ActionCard(Color color, Integer score, ActionCardType type) 
  {
    super(color, score);
    this.type = type;
  }

  //Copy Constructor
  public ActionCard(ActionCard actionCard) 
  {
    super(actionCard);
    this.type = actionCard.type;
  }
  
  //Getters and Setters
  public ActionCardType getType() 
  {
    return type;
  } 
  //Abstract Methods  
  public abstract String applyNormalEffect(Round round);
  public abstract String applyStartingEffect(Round round);

  //Methods 
  @Override
  public boolean isPlayable(Card topCard)
  {
    if (topCard.isActionCard()) 
    {
      ActionCard actionCard = (ActionCard) topCard;
      return actionCard.getColor() == this.getColor() || actionCard.getType() == this.getType() || this.getType() == ActionCardType.SHUFFLE_HANDS;
    }
    else return topCard.getColor() == this.getColor();
  }

  public boolean isWild() 
  {
    return this.getType() == ActionCardType.WILD ||
           this.getType() == ActionCardType.WILD_DRAW_FOUR ||
           this.getType() == ActionCardType.SHUFFLE_HANDS;
  }

  @Override
  public String toString() {
    return super.getColor().getName() + " " + this.getType().getName();
  }
}
