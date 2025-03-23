package Exceptions;

public class PlayerMoveIsNotValidException extends Exception {
  public PlayerMoveIsNotValidException() {
    super("PlayerMove object is not valid.");
  }

  public PlayerMoveIsNotValidException(String errorMsg) {
    super(errorMsg);
  }
  
}
