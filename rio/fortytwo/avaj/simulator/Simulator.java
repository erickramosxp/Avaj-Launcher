package rio.fortytwo.avaj.simulator;

import rio.fortytwo.avaj.simulator.ScenarioReader;
public class Simulator {
    

    public static void main(String[] args) {
        
        if (args.length != 1) {
            throw new IllegalArgumentException("Numbers of arguments invalid.");
        }

        ScenarioReader reader = new ScenarioReader(args[0]);

        try {
            reader.validFile();
            reader.validInput();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
