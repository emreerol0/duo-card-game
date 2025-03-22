package DuoCardGame;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import Logging.CSVLogger;

public class Game {
  private final int MINIMUM_PLAYER = 2;
  private final int MAXIMUM_PLAYER = 4;

  private List<Player> players;
  private IDeck deck;
  private ScoreManager scoreManager;
  private CSVLogger logger;
  private Announcer announcer;
  private boolean isGameOver;

  public Game() {
    this.players = initializePlayers();
    this.deck = new Deck();
    this.scoreManager = new ScoreManager();
    this.logger = new CSVLogger();
    this.announcer = new Announcer();
    this.isGameOver = false;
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

  private void startGame() {
    while (!isGameOver) {
      Round round = new Round();
      round.playRound(players);
    }
  }

  private void endGame() {

  }


}
