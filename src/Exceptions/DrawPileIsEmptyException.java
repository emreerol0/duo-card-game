package Exceptions;

public class DrawPileIsEmptyException extends Exception {
  public DrawPileIsEmptyException() {
    super("Draw pile is empty.");
  }

  public DrawPileIsEmptyException(String errorMsg) {
    super(errorMsg);
  }
  
}
