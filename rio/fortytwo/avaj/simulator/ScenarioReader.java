package rio.fortytwo.avaj.simulator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import rio.fortytwo.avaj.exceptions.InvalidScenarioException;
import rio.fortytwo.avaj.exceptions.ScenarioFileException;

public class ScenarioReader {
    

    private String filePath;
    private int roundTimes;
    private List<String> lines;
    private List<Flyable> flyables = new ArrayList<>();

    public ScenarioReader(String file) {
        this.filePath = file;
    }

    public void validFile() throws ScenarioFileException, InvalidScenarioException {

        if (!Files.exists(Path.of(filePath))) {
            throw new ScenarioFileException("File not found");
        }

        try {
            lines = Files.readAllLines(Paths.get(filePath));

            if (lines.size() == 0) {
                throw new InvalidScenarioException("File cannot be empty");
            }
            /* Primeira linha do arquivo e a quantidade de rodadas */
            roundTimes = Integer.parseInt(lines.get(0).trim());
            if (roundTimes <= 0) {
                throw new InvalidScenarioException("Number of rounds must be a positive integer.");
            }

            if (lines.size() <= 1) {
                throw new InvalidScenarioException("There aren't enough elements.");
            }
            // lines.forEach(System.out::println);
            lines.remove(0);
            
        } catch (NumberFormatException e) {
            throw new InvalidScenarioException("First line must be a valid positive integer.");
        }
        catch (IOException e) {
            throw new ScenarioFileException("Error reading scenario file: " + e.getMessage());
        }



    }

    public void validInput() throws InvalidScenarioException {


        for (String l : lines) {

            String[] line = l.split(" ");

            if (line.length != 5) {
                throw new InvalidScenarioException("Invalid number of arguments, please verify the scenario file, the correct format is:\n [TYPE] [NAME] [LONGITUDE] [LATITUDE] [HEIGHT]");
            }

            int longitude = parseCoordinate(line[2]);
            int latitude = parseCoordinate(line[3]);
            int height = parseCoordinate(line[4]);

            Coordinates coordinate = new Coordinates(longitude, latitude, height);
            flyables.add(AircraftFactory.getInstance().newAircraft(line[0], line[1], coordinate));
        }
    }

    private int parseCoordinate(String str) throws InvalidScenarioException {
        
        if(str == null || str.isEmpty()) {
            throw new InvalidScenarioException("The coordinates cannot be empty, please verify the scenario file");
        }

        try {
            int nb = Integer.parseInt(str);
            if (nb < 0)
                throw new InvalidScenarioException("The coordinates must be positive integer numbers, please verify the scenario file");
            return nb;
        } catch (NumberFormatException e) {
            throw new InvalidScenarioException("The coordinates must be integer numbers, please verify the scenario file");
        }
    }

    public int getRoundTimes() {
        return  this.roundTimes;
    }

    public List<Flyable> getFlyables() {
        return this.flyables;
    }
}
