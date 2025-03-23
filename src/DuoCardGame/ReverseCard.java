package DuoCardGame;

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
  public void applyNormalEffect(Round round) {
    round.getTurnManager().reverseDirection();
  }

  @Override
  public void applyStartingEffect(Round round) {
    round.getTurnManager().advance();
    applyNormalEffect(round);
  }
}
