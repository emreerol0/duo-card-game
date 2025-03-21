package DuoCardGame;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public enum Color {
  BLUE,
  GREEN,
  RED,
  YELLOW,
  NONE;

  public static List<Color> getColors() {
    return Arrays.stream(Color.values())
                 .filter(color -> color != NONE)
                 .toList();
  }
}
