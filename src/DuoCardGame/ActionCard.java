package DuoCardGame;

public abstract class ActionCard extends Card{
  public ActionCard(Color color, int score) {
      super(color, score);
    }
  
    public abstract void applyEffect();
}
