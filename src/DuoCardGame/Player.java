package DuoCardGame;

import java.util.ArrayList;
import java.util.List;

public class Player {
  private String name;
  private List<Card> hand;
  // skorun playerda durmasına gerek olmayabilir bence direkt ScoreManager ele göre kendi de hesaplayabilir

  public Player() {
    this.name = "";
    this.hand = new ArrayList<>();
  }

  public Player(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public List<Card> getHand() {
    return new ArrayList<Card>(hand);
  }

  public void drawCard(Card card) {
    hand.add(card);
  }

  public boolean isHandEmpty() {
    return hand.size() == 0;
  }
}
