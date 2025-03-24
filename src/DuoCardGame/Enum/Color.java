package DuoCardGame.Enum;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum Color {
  BLUE("Blue"),
  GREEN("Green"),
  RED("Red"),
  YELLOW("Yellow"),
  NONE("");

  private final String name;

  Color(String name) {
    this.name = name;
  }

  public static List<Color> getColors() {
    return Arrays.stream(Color.values())
                 .filter(color -> color != NONE)
                 .collect(Collectors.toList());
  }

  public String getName() {
    return this.name;
  }
}
