package rio.fortytwo.avaj.simulator;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class ScenarioReader {
    

    private String filePath;
    private int roundTimes;

    public ScenarioReader(String file) {
        this.filePath = file;
    }

    public void validFile() throws FileNotFoundException {

        if (!Files.exists(Path.of(filePath))) {
            throw new FileNotFoundException();
        }

        try {
            List<String> lines = Files.readAllLines(Paths.get(filePath));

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

            
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        catch (IOException e) {
            e.printStackTrace();
        }


    }
}
