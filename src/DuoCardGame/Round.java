package DuoCardGame;

import java.util.List;

import Exceptions.DeckIsEmptyException;
import Exceptions.DrawPileIsEmptyException;
import Exceptions.PlayerMoveIsNotValidException;
import Exceptions.RoundObjectIsNotValidException;

public class Round {
  private TurnManager turnManager;
  private DrawPile drawPile;
  private DiscardPile discardPile;
  private Dealer dealer;
  private Color currentColor;
  private boolean isValid;

  public Round() {
    this.turnManager = new TurnManager();
    this.drawPile = new DrawPile();
    this.discardPile = new DiscardPile();
    this.dealer = new Dealer();
    this.isValid = this.checkIsValid();
  }

  public Round(List<Player> players, Deck deck) throws DrawPileIsEmptyException, DeckIsEmptyException {
    // create the turn manager;
    this.turnManager = new TurnManager(players);
    // decide dealer
    this.dealer = new Dealer();
    this.dealer.setName(selectDealer(players, deck));
    // decicde starting player
    turnManager.initStartingTurn(dealer);
    // shuffle and deal
    this.drawPile = this.dealer.dealCards(deck, turnManager);
    // draw a card to start the discard pile
    this.discardPile = this.dealer.startDiscardPile(this);
    // object is now valid
    this.isValid = this.checkIsValid();
  }

  public Player playRound(Announcer announcer) throws RoundObjectIsNotValidException, 
                                                      DrawPileIsEmptyException, 
                                                      PlayerMoveIsNotValidException {
    if (this.isValid) {
      Player winner = null;
      int turn = 0;
      while (winner == null && turn < 109) {
        if (this.drawPile.isEmpty()) {
          this.drawPile.replenishDrawPile(discardPile);
        }

        Card topCard = this.discardPile.getDeck().peek();
        Player currPlayer = this.turnManager.getCurrentAndAdvance();
        PlayerMove playerMove = currPlayer.playTurn(topCard, this.drawPile);

        if (!playerMove.isValid()) {
          throw new PlayerMoveIsNotValidException();
        }

        announcer.announceTurn(this.turnManager.getGameDirection(), playerMove, this.turnManager.getPlayers());

        Card playedCard = playerMove.getPlayedCard();
        // player can't play a card go to next turn
        if (playedCard == null) {
          continue;
        }

        if (playedCard.isActionCard()) {
          ActionCard playedActionCard = (ActionCard) playedCard;
          playedActionCard.applyEffect(this);
        }

        this.discardPile.discardCard(playedCard);

        if (currPlayer.isHandEmpty()) {
          winner = currPlayer;
        }

        turn++;
      }

      return winner;
    } else {
      throw new RoundObjectIsNotValidException();
    }
  }

  public TurnManager getTurnManager() {
    return this.turnManager;
  }

  public DrawPile getDrawPile() {
    return this.drawPile;
  }

  public DiscardPile getDiscardPile() {
    return this.discardPile;
  }

  public Dealer getDealer() {
    return this.dealer;
  }

  public Color getCurrentColor() {
    return currentColor;
  }

  public void setCurrentColor(Color newColor) {
    this.currentColor = newColor;
  }

  private String selectDealer(List<Player> players, Deck deck) throws DrawPileIsEmptyException, DeckIsEmptyException {
    String playerWithHighestCard = players.get(0).getName();
    int highestCardScore = 0;

    for (Player player: players) {
      Card card = deck.drawRandomCard();
      int score = card.getCardScore();
      if (score > highestCardScore) {
        playerWithHighestCard = player.getName();
        highestCardScore = score;
      }
    }

    return playerWithHighestCard;
  }

  private boolean checkIsValid() {
    if (turnManager == null) return false;
    if (dealer == null || dealer.getName() == null || dealer.getName().isEmpty()) return false;
    if (drawPile == null || drawPile.getDeck() == null || drawPile.getDeck().isEmpty()) return false;
    if (discardPile == null || discardPile.getDeck() == null || discardPile.getDeck().isEmpty()) return false;

    return true;
  }
}
