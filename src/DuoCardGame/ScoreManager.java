package DuoCardGame;

import java.util.List;

public class ScoreManager {

    private static final int WINNING_SCORE = 500;

    // Empty default constructor.
    public ScoreManager() {

    }

    /**
     * Calculates the score for the round.
     * The round score is determined by summing the scores of all the cards
     * in the hands of all players except the winner.
     *
     * @param winner  the player who won the round
     * @param players the list of all players in the game
     * @return the total points accumulated from the opponents' hands
     */
    public int calculateRoundScore(Player winner, List<Player> players) {
        int roundScore = 0;
        for (Player player : players) {
            // Skip the winner.
            if (player != winner) {
                // Assumes Player has a getHand() method, and Hand has a getScore() method.
                roundScore += player.getHand().getScore();
            }
        }
        return roundScore;
    }

    /**
     * Updates the given player's cumulative score by adding the specified points.
     *
     * @param player the player whose score is to be updated
     * @param points the points to add to the player's score
     */
    public void updatePlayerScore(Player player, int points) {
        int newScore = player.getScore() + points;
        player.setScore(newScore);
    }

    /**
     * 
     * ???????? Burda tek player'a mı bakıcak yoksa player listesini her round iterate edip oyun bitti mi diye bakcak bilemedim.
     * 
     * Checks if the player's cumulative score has reached or exceeded the winning threshold.
     *
     * @param player the player to check for game over condition
     * @return true if the player's score is greater than or equal to the winning score, false otherwise
     */
    public boolean isGameOver(Player player) {
        return player.getScore() >= WINNING_SCORE;
    }
}
