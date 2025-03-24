package DuoCardGame.Card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import DuoCardGame.Enum.*;
import DuoCardGame.Player.Player;
import DuoCardGame.Game.Round;
import DuoCardGame.Manager.TurnManager;;

public class ShuffleHandsCard extends ActionCard {

    private Color chosenColor;

    // Default constructor
    public ShuffleHandsCard() 
    {
        super();
        this.chosenColor = null;
    }
    // Full constructor
    public ShuffleHandsCard(Color color)
    {
        super(color, 40, ActionCardType.SHUFFLE_HANDS);
        this.chosenColor = null;
    }
    // Copy constructor
    public ShuffleHandsCard(ShuffleHandsCard shuffleHandsCard) 
    {
        super(shuffleHandsCard);
        this.chosenColor = shuffleHandsCard.chosenColor;
    }

    @Override
    public String applyNormalEffect(Round round) {
            StringBuilder sb = new StringBuilder();
            sb.append("All cards are gathered in the shuffle pile.");
            // 1. Get all players from the game engine.
            List<Player> players = round.getTurnManager().getPlayers(); // Assumed accessor
            
            // 2. Collect all cards from every player's hand into a Shuffle Pile.
            ArrayList<Card> shufflePile = new ArrayList<>();
            for (Player player : players) 
            {
                // Assume that Hand has a method removeAllCards() that empties the hand and returns its cards.
                ArrayList<Card> cardsFromHand = player.getHand().removeAllCards();
                shufflePile.addAll(cardsFromHand);
            }
            
            // 3. The current player shuffles the pile.
            Player currentPlayer = round.getTurnManager().getCurrentPlayer();
            sb.append(currentPlayer.getName()).append(" redistributes the cards.");
            Collections.shuffle(shufflePile);
            
            // 4. Determine redistribution order using the TurnManager.
            TurnManager turnManager = round.getTurnManager();
            int numPlayers = turnManager.getPlayerSize();
            
            // Find the index of the current player in the players list.
            int currentIndex = players.indexOf(currentPlayer);
            
            // Determine the starting index for distribution.
            int startIndex;
            if (turnManager.getGameDirection() == Direction.LEFT) 
            {
                startIndex = (currentIndex + 1) % numPlayers;
            } else 
            {
                startIndex = (currentIndex - 1 + numPlayers) % numPlayers;
            }
            
            // 5. Distribute the cards round-robin until the Shuffle Pile is empty.
            int distributeIndex = startIndex;
            while (!shufflePile.isEmpty()) 
            {
                Player p = players.get(distributeIndex);
                Card cardToDeal = shufflePile.remove(0);
                p.getHand().addCard(cardToDeal);
                // Advance the index based on the game direction.
                if (turnManager.getGameDirection() == Direction.LEFT)
                {
                    distributeIndex = (distributeIndex + 1) % numPlayers;
                } else 
                {
                    distributeIndex = (distributeIndex - 1 + numPlayers) % numPlayers;
                }
            }
            
            // 6. As this card functions as a Wild card, let the current player choose the next color.
            Color chosenColor = chooseNextColor(currentPlayer);
            setChosenColor(chosenColor);
            sb.append("New color: ").append(chosenColor.getName());

            return sb.toString();
    }
    

    @Override
    public String applyStartingEffect(Round round) {
        Color chosenColor = chooseNextColor(round.getTurnManager().getNext());
        setChosenColor(chosenColor);
        round.getTurnManager().advance();
        return "New color: " + chosenColor.getName();
    }

    @Override
    public Color getColor() {
        return this.chosenColor != null ? this.chosenColor : super.getColor();
    }

    public Color getChosenColor() {
        return this.chosenColor;
    }

    public void setChosenColor(Color chosenColor) {
        this.chosenColor = chosenColor;
    }
    
    private Color chooseNextColor(Player player) 
    {
        Map<Color, Integer> colorCount = new HashMap<>();
        // Initialize counts for all valid colors.
        for (Color color : Color.getColors()) 
        {
            colorCount.put(color, 0);
        }
        // Assumes that Hand has a getCards() method returning an ArrayList<Card>.
        for (Card card : player.getHand().getCards()) 
        {
            if (card.getColor() != Color.NONE) 
            {
                colorCount.put(card.getColor(), colorCount.get(card.getColor()) + 1);
            }
        }
        
        int maxCount = -1;
        ArrayList<Color> topColors = new ArrayList<>();
        for (Map.Entry<Color, Integer> entry : colorCount.entrySet()) {
            int count = entry.getValue();
            if (count > maxCount) 
            {
                maxCount = count;
                topColors.clear();
                topColors.add(entry.getKey());
            } else if (count == maxCount) 
            {
                topColors.add(entry.getKey());
            }
        }
        
        // Return the unique top color, or choose randomly if there is a tie.
        if (topColors.size() == 1)
        {
            return topColors.get(0);
        } else 
        {
            int randomIndex = new Random().nextInt(topColors.size());
            return topColors.get(randomIndex);
        }
    }
}
