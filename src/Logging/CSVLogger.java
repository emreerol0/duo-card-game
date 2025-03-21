package Logging;
import java.io.*;

public class CSVLogger {
  private String filePath;

  public CSVLogger() {
    this.filePath = "";
    this.initFile();
  }

  public CSVLogger(String filePath) {
    this.filePath = filePath;
    this.initFile();
  }

  private void initFile() {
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
        bw.write("Round, Player 1, Player 2, Player 3, Player 4");
      }


    } catch (IOException e) {
      e.printStackTrace();
    }
  }

}
