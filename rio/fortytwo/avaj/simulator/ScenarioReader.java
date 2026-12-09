package rio.fortytwo.avaj.simulator;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ScenarioReader {
    

    private String filePath;
    private int roundTimes;
    private List<String> lines;
    private List<List<String>> content = new ArrayList<>();
    private List<String> aircrafts = List.of("Balloon", "JetPlane", "Helicopter");

    public ScenarioReader(String file) {
        this.filePath = file;
    }

    public void validFile() throws FileNotFoundException {

        if (!Files.exists(Path.of(filePath))) {
            throw new FileNotFoundException();
        }

        try {
            lines = Files.readAllLines(Paths.get(filePath));

            if (lines.size() == 0) {
                throw new IllegalArgumentException("File cannot be empty");
            }
            /* Primeira linha do arquivo e a quantidade de aeronaves */
            roundTimes = Integer.parseInt(lines.get(0));
            if (roundTimes == 0) {
                throw new IllegalArgumentException("Numbers of rounds cannot be zero");
            }

            if (lines.size() <= 1) {
                throw new IllegalArgumentException("There aren't enough elements.");
            }
            // lines.forEach(System.out::println);
            lines.remove(0);
            
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        catch (IOException e) {
            e.printStackTrace();
        }



    }

    public void validInput() {


        lines.forEach(l -> {

            String[] line = l.split(" ");

            if (line.length != 5) {
                throw new IllegalArgumentException("Invalid number of arguments, please verify the scenario file, the correct format is:\n [TYPE] [NAME] [LONGITUDE] [LATITUDE] [HEIGHT]");
            }

            if (!validAircraftType(line[0])) {
                throw new IllegalArgumentException("Invalid type of Aircraft, please verify the scenario file, allowed types is Balloon, JetPlane and Helicopter");
            }

            if(!isNumeric(line[2]) || !isNumeric(line[3]) || !isNumeric(line[4])) {
                throw new IllegalArgumentException("The coordinates must be integer numbers, please verify the scenario file");
            }


            content.add(List.of(line));
        });

        content.forEach(
            c -> {
                System.out.println(c);
            }
        );
    }

    private boolean validAircraftType(String Aircraft) {

        return aircrafts.contains(Aircraft);
    }

    private boolean isNumeric(String str) {
        
        if(str == null || str.isEmpty()) {
            return false;
        }

        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
