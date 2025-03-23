package DuoCardGame;

public class SkipCard extends ActionCard{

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
  public void applyEffect(Round round) 
  {
    round.getTurnManager().skipTurn();
  }
    
}
