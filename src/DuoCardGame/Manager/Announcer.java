package DuoCardGame.Manager;

import java.util.List;

import DuoCardGame.Player.Player;
import DuoCardGame.Player.PlayerMove;
import DuoCardGame.Card.Card;
import DuoCardGame.Enum.Direction;

public class Announcer {

    // Empty default constructor
    public Announcer() {

    }

    /**
     * Announces the game setup details including the dealer,
     * players and their 7 cards, and the starting card of the discard pile.
     *
     * @param info A formatted string containing game setup details.
     */
    public void announceRoundStart(String dealer, List<Player> players, Card startingCard) {
        StringBuilder sb = new StringBuilder();
        sb.append("Dealer: ").append(dealer).append("\n");
    
        for (Player player : players) {
            sb.append(player.getName()).append(": ").append(player.getHand().getCards()).append("\n");
        }
    
        sb.append("Starting card of Discard Pile: ").append(startingCard).append("\n");

        System.out.println("=== Game Setup ===");
        System.out.println(sb);
        System.out.println("==================");
    }

    /**
     * Announces turn details during gameplay, such as the game direction,
     * the current player, and the action (playing a card or drawing one).
     *
     * @param info A formatted string containing turn details.
     */
    public void announceTurn(Direction gameDirection, PlayerMove playerMove, 
                            List<Player> players, Card topCard, String effect) {
        StringBuilder sb = new StringBuilder();
    
        sb.append("Game Direction: ").append(gameDirection).append("\n");
        sb.append("Top card ").append(topCard).append("\n");
        sb.append("Current color: ").append(topCard.getColor().getName()).append("\n");
        
        // Announce drawn card (if not played)
        if (playerMove.isCardDrawn()) {
            sb.append(playerMove.getPlayer().getName())
              .append(" drew ")
              .append(playerMove.getDrawnCard())
              .append("\n");
        }

        // Announce played card
        if (playerMove.isCardPlayed()) {
            sb.append(playerMove.getPlayer().getName())
              .append(" played ")
              .append(playerMove.getPlayedCard())
              .append(". ");
            
            if (playerMove.isActionCardPlayed()) {
                sb.append("\n");
                sb.append(effect);
            } 

            sb.append("\n");
        }


        for (Player player : players) {
            sb.append(player.getName()).append(": ").append(player.getHand().getCards()).append("\n");
        }
    
        System.out.println("--- Turn Info ---");
        System.out.print(sb);
        System.out.println("-----------------");
    }    

    /**
     * Announces the end of the round.
     *
     * @param info A formatted string summarizing the round end.
     */
    public void announceRoundEnd(int roundCount, Player winner) {
        StringBuilder sb = new StringBuilder();
        sb.append("Round ").append(roundCount).append(" ended. The winner: ").append(winner.getName());

        System.out.println("=== Round End ===");
        System.out.println(sb);
        System.out.println("=================");
    }

    /**
     * Announces the game winner and final score.
     *
     * @param info A formatted string stating the winner and the score.
     */
    public void announceGameWinner(Player gameWinner) {
        StringBuilder sb = new StringBuilder();
        sb.append("The game ended. \nWinner: ").append(gameWinner.getName()).append("\n");
        sb.append("Score: ").append(gameWinner.getScore());

        System.out.println("+++ Game Winner +++");
        System.out.println(sb);
        System.out.println("+++++++++++++++++++");
    }
}

