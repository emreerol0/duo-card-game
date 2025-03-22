package DuoCardGame;

public class Announcer {

    // Empty default constructor
    public Announcer () {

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
    public void announceRoundStart(String info) {
        System.out.println("=== Game Setup ===");
        System.out.println(info);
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
    public void announceTurn(String info) {
        System.out.println("--- Turn Info ---");
        System.out.println(info);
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
    public void announceRoundEnd(String info) {
        System.out.println("=== Round End ===");
        System.out.println(info);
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
    public void announceGameWinner(String info) {
        System.out.println("+++ Game Winner +++");
        System.out.println(info);
        System.out.println("+++++++++++++++++++");
    }
}

