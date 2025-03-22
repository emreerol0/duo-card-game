package Exceptions;

public class EmptyDeckException extends Exception{
  public EmptyDeckException() {
    super("The deck is empty.");
  }

  public EmptyDeckException(String errorMsg) {
    super(errorMsg);
  }
  
}
