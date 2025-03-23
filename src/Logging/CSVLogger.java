package Logging;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import DuoCardGame.Player;

public class CSVLogger {

    private String filePath;

    public CSVLogger(String filePath, List<Player> players) {
        this.filePath = filePath;
        initCSV(filePath, players); 
    }
    
    private void initCSV(String filePath, List<Player> players) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath, false))) {
            pw.print(""); // clear
        } catch (IOException e) {
            System.err.println("Error resetting CSV file: " + e.getMessage());
        }
    
        // Auto-generate header
        StringBuilder header = new StringBuilder("Round");
        for (Player player : players) {
            header.append(",").append(player.getName());
        }
        logHeader(header.toString());
    }

    /**
     * Logs a single line to the CSV file (in append mode).
     *
     * @param csvLine The CSV-formatted string to append.
     */
    private void logLine(String csvLine) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath, true))) {
            pw.println(csvLine);
        } catch (IOException e) {
            System.err.println("Error writing to CSV file: " + e.getMessage());
        }
    }

    /**
     * Logs the header row, e.g. "Round,Player1,Player2,Player3,Player4"
     */
    public void logHeader(String headerLine) {
        logLine(headerLine);
    }

    /**
     * Logs the status for one round in CSV format,
     * e.g. "1,200,100,0,0" if Round=1 and players' scores are 200,100,0,0.
     */
    public void logRoundStatus(int roundCount, List<Player> players, Player winner) {
        StringBuilder line = new StringBuilder("Round " + roundCount + ", ");
    
        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);
            // if winner get its score, otherwise score is 0
            int score = player.getScore();
            line.append(score);
    
            if (i < players.size() - 1) {
                line.append(", ");
            }
        }
    
        logLine(line.toString());
    }
    
    /**
     * Logs the final winner row, e.g. "Winner,Player1,Score,503"
     */
    public void logGameStatus(String gameInfo) {
        logLine(gameInfo);
    }
}


/*
    Örnek Kullanım:
 *      
 *      CSVLogger logger = new CSVLogger("sample.csv");
        
        // 1. Write the header row
        logger.logHeader("Round,Player1,Player2,Player3,Player4");
        
        // 2. Suppose we have 2 rounds of data:
        // Round 1: P1=200, P2=100, P3=0, P4=0
        logger.logRoundStatus("1,200,100,0,0");
        
        // Round 2: P1=300, P2=0, P3=0, P4=0
        logger.logRoundStatus("2,300,0,0,0");
        
        // 3. Final winner row
        logger.logGameStatus("Winner,Player1");
 */
