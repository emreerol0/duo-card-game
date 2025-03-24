package DuoCardGame.Enum;

public enum ActionCardType {
    DRAW_TWO("Draw Two"),
    REVERSE("Reverse"),
    SKIP("Skip"),
    WILD("Wild"),
    WILD_DRAW_FOUR("Wild Draw Four"),
    SHUFFLE_HANDS("Shuffle Hands"),
    DEFAULT("Default");

    private final String name;

    ActionCardType(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}