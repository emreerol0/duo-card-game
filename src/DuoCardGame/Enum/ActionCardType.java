package DuoCardGame.Enum;

public enum ActionCardType {
    DRAW_TWO("Draw Two", "Next player draws two cards"),
    REVERSE("Reverse", "Reverses game direction"),
    SKIP("Skip", "Skips the next player"),
    WILD("Wild", "Player chooses a new color"),
    WILD_DRAW_FOUR("Wild Draw Four", "Player chooses a new color and next player draws four cards"),
    SHUFFLE_HANDS("Shuffle Hands", "All players shuffle and redistribute hands"),
    DEFAULT("Default", "No special effect");

    private final String name;
    private final String effect;

    ActionCardType(String name, String effect) {
        this.name = name;
        this.effect = effect;
    }

    public String getName() {
        return this.name;
    }

    public String getEffect() {
        return effect;
    }
}