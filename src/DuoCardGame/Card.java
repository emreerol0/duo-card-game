package DuoCardGame;

public abstract class Card {
  private Color color;
  private final int score;

  public Card(Color color, int score) {
    this.color = color;
    this.score = score;
  }

  public abstract boolean isPlayable(Card topCard);
  
  public Color getColor() {
    return color;
  }

  public int getScore() {
    return score;
  }
  @Override
    public String toString() {
        return getColor() + " " + getScore();
    }
}
