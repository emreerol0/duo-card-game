package DuoCardGame.Game;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import DuoCardGame.Player.Player;
import DuoCardGame.Player.Dealer;
import DuoCardGame.Deck.Deck;
import DuoCardGame.Card.Card;
import DuoCardGame.Manager.*;

import Exceptions.DeckIsEmptyException;
import Exceptions.DiscardPileIsEmptyException;
import Exceptions.DrawPileIsEmptyException;
import Exceptions.DrawPileNotEmptyException;
import Exceptions.PlayerMoveIsNotValidException;
import Exceptions.RoundObjectIsNotValidException;
import Logging.CSVLogger;

public class Game {
  private final int MINIMUM_PLAYER = 2;
  private final int MAXIMUM_PLAYER = 4;

  private List<Player> players;
  private Deck deck;
  private ScoreManager scoreManager;
  private CSVLogger logger;
  private Announcer announcer;

  public Game() {
    this.players = initializePlayers();
    this.deck = new Deck();
    this.scoreManager = new ScoreManager();
    this.logger = new CSVLogger("./game.csv", this.players);
    this.announcer = new Announcer();
  }

  public void startGame() {
    int roundCount = 1;

    Player gameWinner = null;
    while (gameWinner == null) {
      try {
        Deck copyDeck = new Deck(this.deck.getDeck());
        Round round = new Round(this.players, copyDeck);
        Dealer dealer = round.getDealer();
        Card startingCard = round.getDiscardPile().getTopCard();

        this.announcer.announceRoundStart(dealer.getName(), players, startingCard);
        Player winner = round.playRound(this.announcer);
        this.announcer.announceRoundEnd(roundCount, winner);

        int roundScore = this.scoreManager.calculateRoundScore(winner, players);
        this.scoreManager.updatePlayerScore(winner, roundScore);
        this.logger.logRoundStatus(roundCount, players, winner);

        gameWinner = this.scoreManager.isGameOver(players);

        // clear the hands of the players after each round
        this.resetHands();
        roundCount++;
      } catch (RoundObjectIsNotValidException 
              | DrawPileIsEmptyException 
              | DiscardPileIsEmptyException
              | PlayerMoveIsNotValidException
              | DeckIsEmptyException
              | DrawPileNotEmptyException e) {
        e.printStackTrace();
      }
    }

    this.announcer.announceGameWinner(gameWinner);
    this.logger.logWinner(gameWinner.getName());
  }

  private List<Player> initializePlayers() {
    // generate a random number between MINIMUM_PLAYER and MAXIMUM_PLAYER
    Random random = new Random();
    int randomPlayerCount = random.nextInt(MAXIMUM_PLAYER - MINIMUM_PLAYER + 1) + MINIMUM_PLAYER;

    List<Player> players = new ArrayList<>();

    for (int i=0; i<randomPlayerCount; i++) {
      Player player = new Player("Player " + (i+1));
      players.add(player);
    }

    return players;
  }

  private void resetHands() {
    for (Player player: this.players) {
      player.getHand().removeAllCards();
    }
  }
}
