package DuoCardGame.Manager;

import java.util.ArrayList;
import java.util.List;

import DuoCardGame.Player.Player;
import DuoCardGame.Player.Dealer;
import DuoCardGame.Enum.Direction;

public class TurnManager {
  private List<Player> players;
  private Direction gameDirection;
  private int currentTurn;
  private boolean isValid;
  
  public TurnManager() {
    this.players = new ArrayList<>();
    this.gameDirection = Direction.LEFT;
    this.currentTurn = 0;
    this.isValid = this.checkIsValid();
  }

  public TurnManager(List<Player> players) {
    this.players = players;
    this.gameDirection = Direction.LEFT;
    this.currentTurn = 0;
    this.isValid = this.checkIsValid();
  }

  public TurnManager(List<Player> players, Direction direction, int currentTurn) {
    this.players = players;
    this.gameDirection = direction;
    this.currentTurn = currentTurn;
    this.isValid = this.checkIsValid();
  }

  public Direction getGameDirection()   {
    return this.gameDirection;
  }

  public void setGameDirection(Direction direction)   {
    this.gameDirection = direction;
  }

  public void reverseDirection() {
    Direction dir = (this.gameDirection == Direction.RIGHT) 
                      ? Direction.LEFT 
                      : Direction.RIGHT;
                      
    setGameDirection(dir);
  }

  public List<Player> getPlayers() {
    return new ArrayList<>(this.players);
  }

  public Player getCurrentPlayer()   {
    return players.get(this.currentTurn);
  }

  public Player getCurrentAndAdvance()   {
    Player currPlayer = this.getCurrentPlayer();
    this.setTurn(this.increaseTurn(1));
    return currPlayer;
  }

  public Player getNext()   {
    int next = this.increaseTurn(1);
    return players.get(next);
  }

  public void initStartingTurn(Dealer dealer)   {
    int index = 0;
    int size = this.getPlayerSize();

    for (int i=0; i<players.size(); i++) {
      Player currPlayer = players.get(i);
      if (currPlayer.getName().equals(dealer.getName())) {
        index = i;
      }
    }

    this.currentTurn = (this.gameDirection == Direction.RIGHT) 
                      ? ((index) % size) 
                      : ((index + size) % size); 
  }

  public int getPlayerSize()   {
    return players.size();
  }

  public boolean getIsValid() {
    return this.isValid;
  }

  public void advance()   {
    setTurn(increaseTurn(1));
  }

  private int increaseTurn(int n)   {
    int size = this.getPlayerSize();

    return (this.gameDirection == Direction.RIGHT)
            ? ((this.currentTurn + n) % size)
            : ((this.currentTurn - n + size) % size);
  }

  private void setTurn(int turn)   {
    this.currentTurn = turn;
  }

  private boolean checkIsValid() {
    if (players == null || (players != null && players.size() == 0)) return false;
    if (gameDirection != Direction.LEFT && gameDirection != Direction.RIGHT) return false;
    if (currentTurn < 0 || currentTurn > players.size()) return false;

    return true;
  }
}
