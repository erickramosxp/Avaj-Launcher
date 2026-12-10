package rio.fortytwo.avaj.simulator;

import java.util.List;

import rio.fortytwo.avaj.exceptions.InvalidScenarioException;
import rio.fortytwo.avaj.exceptions.ScenarioFileException;
import rio.fortytwo.avaj.simulator.ScenarioReader;
import rio.fortytwo.avaj.weather.WeatherTower;
public class Simulator {
    

    public static void main(String[] args) {
        
        if (args.length != 1) {
            System.out.println("Error: Numbers of arguments invalid.");
            return ;
        }

        ScenarioReader reader = new ScenarioReader(args[0]);
        try {
            reader.validFile();
            reader.validInput();
        } catch (InvalidScenarioException | ScenarioFileException e) {
            System.out.println("Error: " + e.getMessage());
            return ;
        } 

        try (Logger logger = Logger.getInstance()) {
            WeatherTower weatherTower = new WeatherTower();
    
            List<Flyable> flyables = reader.getFlyables();
    
            for (Flyable flyable: flyables) {
                flyable.registerTower(weatherTower);
            }
    
            for (int i = 0; i < reader.getRoundTimes(); i++) {
                weatherTower.changeWeather();
            }
        }
    }
}
