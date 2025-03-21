package DuoCardGameApp;
import Logging.CSVLogger;

public class App {
    public static void main(String[] args) throws Exception {
        CSVLogger logger = new CSVLogger("./test.csv");
        System.out.println("Test");
    }
}
