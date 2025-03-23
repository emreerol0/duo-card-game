package DuoCardGame;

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
  public void applyNormalEffect(Round round) {
    round.getTurnManager().advance();
  }

  @Override
  public void applyStartingEffect(Round round) {
    applyNormalEffect(round);
    round.getTurnManager().advance();
  }
}
