package DuoCardGame.Player;

import DuoCardGame.Card.Card;

public class PlayerMove {
  private Player player;
  private Card playedCard;
  private Card drawnCard;
  private boolean isValid;

  public PlayerMove() {
    this.player = null;
    this.playedCard = null;
    this.drawnCard = null;
    this.isValid = false;
  }

  public PlayerMove(Player player, Card playedCard, Card drawnCard) {
    this.player = player;
    this.playedCard = playedCard;
    this.drawnCard = drawnCard;
    this.isValid = true;
  }

  public Player getPlayer() {
    return player;
  }

  public void setPlayer(Player player) {
    this.player = player;
  }

  public Card getPlayedCard() {
    return playedCard;
  }

  public void setPlayedCard(Card playedCard) {
    this.playedCard = playedCard;
  }

  public boolean isCardDrawn() {
    return drawnCard != null;
  }

  public boolean isCardPlayed() {
    return this.playedCard != null;
  }

  public boolean isActionCardPlayed() {
    return this.playedCard.isActionCard();
  }

  public Card getDrawnCard() {
    return this.drawnCard;
  }

  public void setDrawnCard(Card drawnCard) {
    this.drawnCard = drawnCard;
  }

  public boolean isValid() {
    return isValid;
  }
}
