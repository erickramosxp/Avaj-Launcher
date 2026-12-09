package rio.fortytwo.avaj.simulator;

import java.io.PrintWriter;

public class Logger implements AutoCloseable {

    private static Logger loggerInstance;
    private PrintWriter file;


    private Logger() {

        try {
            file = new PrintWriter("simulation.txt");
        } catch (Exception e) {
            System.out.println("Error creating simulation.txt: " + e.getMessage());
        }
    }

    public static Logger getInstance() {

        if (loggerInstance == null) {
            loggerInstance = new Logger();
        }
        return loggerInstance;
    }

    public void log(String msg) {
        file.println(msg);
    }

    @Override
    public void close(){
        if (file != null)
            file.close();
    }

}