package Logging;

import java.util.List;

import DuoCardGame.Player.Player;

public interface ILogger {
    void logHeader(String headerLine);
    void logRoundStatus(int roundCount, List<Player> players, Player winner);
    void logGameStatus(String gameInfo);
}
