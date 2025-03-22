package DuoCardGame;

import java.util.ArrayList;
import java.util.List;

public class TurnManager {
  private List<Player> players;
  private Direction gameDirection;
  private int currentTurn;
  private boolean isValid;
  
  public TurnManager() {
    this.players = new ArrayList<>();
    this.gameDirection = Direction.LEFT;
    this.currentTurn = 0;
    this.isValid = false;
  }

  public TurnManager(List<Player> players) {
    this.players = players;
    this.gameDirection = Direction.LEFT;
    this.currentTurn = 0;
    this.isValid = true;
  }

  public TurnManager(List<Player> players, Direction direction, int currentTurn) {
    this.players = players;
    this.gameDirection = direction;
    this.currentTurn = currentTurn;
    this.isValid = true;
  }

  public Player getNext() {
    int size = this.size();

    Player nextPlayer =  (this.gameDirection == Direction.RIGHT) 
            ? (this.players.get((this.currentTurn + 1) % size)) 
            : (this.players.get((this.currentTurn - 1 + size) % size));

    this.nextTurn();
    return nextPlayer;
  }

  public void initStartingTurn(Dealer dealer) {
    int index = 0;
    int size = this.size();

    for (int i=0; i<players.size(); i++) {
      Player currPlayer = players.get(i);
      if (currPlayer.getName().equals(dealer.getName())) {
        index = i;
      }
    }

    this.currentTurn = (this.gameDirection == Direction.RIGHT) 
                      ? ((index + 1) % size) 
                      : ((index - 1 + size) % size); 
  }

  public int size() {
    return players.size();
  }

  private void nextTurn() {
    int size = this.size();

    this.currentTurn = (this.gameDirection == Direction.RIGHT)
                        ? ((this.currentTurn + 1) % size)
                        : ((this.currentTurn - 1 + size) % size);
  }
}
