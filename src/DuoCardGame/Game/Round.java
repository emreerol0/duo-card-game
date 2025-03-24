package DuoCardGame.Game;

import java.util.List;
import java.util.Stack;

import DuoCardGame.Deck.*;
import DuoCardGame.Player.*;
import DuoCardGame.Manager.*;
import DuoCardGame.Card.Card;
import DuoCardGame.Card.ActionCard;

import Exceptions.DeckIsEmptyException;
import Exceptions.DrawPileIsEmptyException;
import Exceptions.DrawPileNotEmptyException;
import Exceptions.PlayerMoveIsNotValidException;
import Exceptions.RoundObjectIsNotValidException;

public class Round {
  private TurnManager turnManager;
  private DrawPile drawPile;
  private DiscardPile discardPile;
  private Dealer dealer;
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
                                                      PlayerMoveIsNotValidException, 
                                                      DrawPileNotEmptyException {
    if (this.isValid) {
      Player winner = null;
      while (winner == null) {
        if (this.drawPile.isEmpty()) {
          this.drawPile.replenishDrawPile(discardPile);
        }

        Card topCard = this.discardPile.getDeck().peek();
        Player currPlayer = this.turnManager.getCurrentPlayer();
        PlayerMove playerMove = currPlayer.playTurn(topCard, this.drawPile);

        if (!playerMove.isValid()) {
          throw new PlayerMoveIsNotValidException();
        }

        String effect = "";
        Card playedCard = playerMove.getPlayedCard();
        
        // if a card is played
        if (playedCard != null) {
          // if the played card is an action card apply the effect
          if (playedCard.isActionCard()) {
            ActionCard playedActionCard = (ActionCard) playedCard;
            effect = playedActionCard.applyNormalEffect(this);
          }
          
          // add played card to the discard pile
          this.discardPile.discardCard(playedCard);
        }

        announcer.announceTurn(this.turnManager.getGameDirection(), playerMove, this.turnManager.getPlayers(), topCard, effect);

        if (currPlayer.isHandEmpty()) {
          winner = currPlayer;
        }
        
        this.turnManager.advance();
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

  private String selectDealer(List<Player> players, Deck deck) throws DrawPileIsEmptyException, DeckIsEmptyException {
    String playerWithHighestCard = players.get(0).getName();
    int highestCardScore = 0;

    // each player draws a random card
    Stack<Card> drawnCards = new Stack<>();
    for (Player player: players) {
      Card card = deck.drawRandomCard();
      int score = card.getCardScore();
      if (score > highestCardScore) {
        playerWithHighestCard = player.getName();
        highestCardScore = score;
      }
      drawnCards.push(card);
    }

    // add the drawn cards back to the deck
    deck.getDeck().addAll(drawnCards);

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
