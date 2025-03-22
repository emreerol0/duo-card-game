package Exceptions;

public class TurnManagerNotValidException extends Exception {
  public TurnManagerNotValidException() {
    super("Turn manager is not valid.");
  }

  public TurnManagerNotValidException(String errorMsg) {
    super(errorMsg);
  }
  
  
}
