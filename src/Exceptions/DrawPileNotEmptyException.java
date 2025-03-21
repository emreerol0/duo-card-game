package Exceptions;

public class DrawPileNotEmptyException extends Exception {
  public DrawPileNotEmptyException() {
    super("Draw pile is not empty.");
  }

  public DrawPileNotEmptyException(String errorMsg) {
    super(errorMsg);
  }
}
