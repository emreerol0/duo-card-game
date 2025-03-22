package DuoCardGame;

import java.util.ArrayList;
import java.util.List;

import Logging.CSVLogger;

public class Game {
  private final int MINIMUM_PLAYER = 2;
  private final int MAXIMUM_PLAYER = 4;

  private List<Player> players;
  private IDeck deck;
  private ScoreManager scoreManager;
  private CSVLogger logger;
  private Announcer announcer;

  public Game() {
    this.players = new ArrayList<>();
    this.deck = new Deck();
    this.scoreManager = new ScoreManager();
    this.logger = new CSVLogger();
    this.announcer = new Announcer();
  }

  private void initializeGame() {

  }

  private void initializePlayers() {
    int randomPlayerCount = (int)(Math.random() * 2) + 2;

    for (int i=0; i<randomPlayerCount; i++) {
      Player player = new Player("Player " + (i+1));
    }
  }
  
  
}
