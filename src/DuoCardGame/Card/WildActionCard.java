package DuoCardGame.Card;

import java.util.*;

import DuoCardGame.Enum.Color;
import DuoCardGame.Enum.ActionCardType;
import DuoCardGame.Player.Player;

public abstract class WildActionCard extends ActionCard {

    private Color chosenColor;

    public WildActionCard() {
        super();
        this.chosenColor = null;
    }

    public WildActionCard(Color color, Integer score, ActionCardType type) {
        super(color, score, type);
        this.chosenColor = null;
    }

    public WildActionCard(WildActionCard card) {
        super(card);
        this.chosenColor = card.getChosenColor();
    }

    public Color getChosenColor() {
        return this.chosenColor;
    }

    public void setChosenColor(Color chosenColor) {
        this.chosenColor = chosenColor;
    }

    @Override
    public Color getColor() {
        return this.chosenColor != null ? this.chosenColor : super.getColor();
    }

    protected Color chooseNextColor(Player player) {
        Map<Color, Integer> colorCount = new HashMap<>();
        for (Color color : Color.getColors()) {
            colorCount.put(color, 0);
        }

        for (Card card : player.getHand().getCards()) {
            if (card.getColor() != Color.NONE) {
                colorCount.put(card.getColor(), colorCount.get(card.getColor()) + 1);
            }
        }

        int maxCount = -1;
        ArrayList<Color> topColors = new ArrayList<>();
        for (Map.Entry<Color, Integer> entry : colorCount.entrySet()) {
            int count = entry.getValue();
            if (count > maxCount) {
                maxCount = count;
                topColors.clear();
                topColors.add(entry.getKey());
            } else if (count == maxCount) {
                topColors.add(entry.getKey());
            }
        }

        return topColors.size() == 1
            ? topColors.get(0)
            : topColors.get(new Random().nextInt(topColors.size()));
    }
}
