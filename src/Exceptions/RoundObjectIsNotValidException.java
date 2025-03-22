package Exceptions;

public class RoundObjectIsNotValidException extends Exception {
  public RoundObjectIsNotValidException() {
    super("Round object is not initialized correctly.");
  }

  public RoundObjectIsNotValidException(String errorMsg) {
    super(errorMsg);
  }
  
}
