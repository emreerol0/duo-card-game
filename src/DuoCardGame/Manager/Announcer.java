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
     * 
     * Örnek:
     * // 1. Game Setup Announcement
        String setupInfo = "Dealer: Alice\n" +
                           "Player1: [Blue 5, Red 2, Yellow 9, Blue 7, Green 4, Red 1, Yellow 3]\n" +
                           "Player2: [Green 5, Blue 8, Red 4, Yellow 1, Blue 6, Green 2, Red 3]\n" +
                           "Player3: [Red 8, Yellow 4, Blue 2, Green 7, Red 3, Yellow 6, Blue 9]\n" +
                           "Starting card of Discard Pile: Blue 5";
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
     * 
     * Örnek:
     *  String turn1 = "Game Direction: LEFT\n" +
                       "Player1 plays Blue 7";

        String turn2 = "Game Direction: LEFT\n" +
                       "Player2 plays ReverseCard (Reverses game direction)";

        String turn3 = "Game Direction: RIGHT\n" +
                       "Player3 draws card: Yellow 2";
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
     * 
     * Örnek:
     * String roundEndInfo = "Round Summary: Player1 wins the round, earning 50 points.";
     * 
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
     * 
     * Örnek:
     * String winnerInfo = "Player1 won the game\nScore: 503";
     */
    public void announceGameWinner(Player gameWinner) {
        StringBuilder sb = new StringBuilder();
        sb.append("The game ended. The game winner: ").append(gameWinner.getName());

        System.out.println("+++ Game Winner +++");
        System.out.println(sb);
        System.out.println("+++++++++++++++++++");
    }
}

