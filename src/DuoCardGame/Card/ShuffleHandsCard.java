package DuoCardGame.Card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import DuoCardGame.Enum.*;
import DuoCardGame.Player.Player;
import DuoCardGame.Game.Round;
import DuoCardGame.Manager.TurnManager;;

public class ShuffleHandsCard extends WildActionCard {
    // Default constructor
    public ShuffleHandsCard() 
    {
        super();
    }
    // Full constructor
    public ShuffleHandsCard(Color color)
    {
        super(color, 40, ActionCardType.SHUFFLE_HANDS);
    }
    // Copy constructor
    public ShuffleHandsCard(ShuffleHandsCard shuffleHandsCard) 
    {
        super(shuffleHandsCard);
    }

    @Override
    public String applyNormalEffect(Round round) {
            StringBuilder sb = new StringBuilder();
            sb.append("All cards are gathered in the shuffle pile. ");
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
            sb.append(currentPlayer.getName()).append(" redistributes the cards. ");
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
}
