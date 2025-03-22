package Logging;
import java.io.*;

public class CSVLogger {
  private String filePath;

  public CSVLogger() {
    this.filePath = "";
    this.initFile(4);
  }

  public CSVLogger(String filePath, int playerCount) {
    this.filePath = filePath;
    this.initFile(playerCount);
  }

  private void initFile(int playerCount) {
    try {
      File csvFile = new File(filePath);

      // if file doesnt exist
      if (!csvFile.exists()) {
        // try to create a new file
        if (csvFile.createNewFile()) {
          System.out.println("CSV file is created at " + filePath);
        } else {
          System.out.println("Couldn't create CSV file...");
        }
      } else {
        System.out.println("Opening CSV file...");
      }

      try (BufferedWriter bw = new BufferedWriter(new FileWriter(csvFile))) {
        bw.write("Round, ");
        for (int i=0; i<playerCount; i++) {
          bw.write("Player " + (i+1));
          if (i != playerCount - 1) {
            bw.write(", ");
          }
        }
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

}
