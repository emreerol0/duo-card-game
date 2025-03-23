package DuoCardGame;

<<<<<<< HEAD
public enum ActionCardType {
    DRAW_TWO("Next player draws two cards"),
    REVERSE("Reverses game direction"),
    SKIP("Skips the next player"),
    WILD("Player chooses a new color"),
    WILD_DRAW_FOUR("Player chooses a new color and next player draws four cards"),
    SHUFFLE_HANDS("All players shuffle and redistribute hands"),
    DEFAULT("No special effect");

    private final String effect;

    ActionCardType(String effect) {
        this.effect = effect;
    }

    public String getEffect() {
        return effect;
    }
=======
public enum ActionCardType 
{
    DRAW_TWO, REVERSE, SKIP, WILD, WILD_DRAW_FOUR, SHUFFLE_HANDS, DEFAULT
>>>>>>> ac203b9 (player altı bir takım değişiklikler)
}
