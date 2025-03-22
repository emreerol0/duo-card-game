package Exceptions;

public class DiscardPileIsEmptyException extends Exception {
  public DiscardPileIsEmptyException() {
    super("Discard pile is empty.");
  }

  public DiscardPileIsEmptyException(String errorMsg) {
    super(errorMsg);
  }
  
}
