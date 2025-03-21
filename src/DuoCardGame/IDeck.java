package DuoCardGame;

import java.util.Stack;

public interface IDeck {
  Stack<Card> shuffle();
  boolean isEmpty();
  int size();
}
