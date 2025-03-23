package Exceptions;

public class DeckIsEmptyException extends Exception {
  public DeckIsEmptyException() {
    super("Deck is empty.");
  }

  public DeckIsEmptyException(String errorMsg) {
    super(errorMsg);
  }
}