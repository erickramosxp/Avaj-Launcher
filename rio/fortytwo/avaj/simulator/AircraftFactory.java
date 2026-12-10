package rio.fortytwo.avaj.simulator;

import rio.fortytwo.avaj.simulator.Flyable;
import rio.fortytwo.avaj.simulator.Coordinates;
import rio.fortytwo.avaj.exceptions.InvalidScenarioException;
import rio.fortytwo.avaj.simulator.Balloon;
import rio.fortytwo.avaj.simulator.Helicopter;
import rio.fortytwo.avaj.simulator.JetPlane;

public class AircraftFactory {

    private static int next_id = 0;
    private static AircraftFactory aircraftFactoryInstance;

    private AircraftFactory() {

    }

    public static AircraftFactory getInstance() {

        if (aircraftFactoryInstance == null)
            aircraftFactoryInstance = new AircraftFactory();

        return aircraftFactoryInstance;
    }

    public Flyable newAircraft(String p_type, String p_name, Coordinates p_coordinates) throws InvalidScenarioException {


        String type = p_type.trim().toLowerCase();
        Flyable flyable;

        switch (type) {
            case "balloon":
                flyable = new Balloon(++next_id, p_name, p_coordinates);
                break;
            case "helicopter":
                flyable = new Helicopter(++next_id, p_name, p_coordinates);
                break;
            case "jetplane":
                flyable = new JetPlane(++next_id, p_name, p_coordinates);
                break;
            default:
                throw new InvalidScenarioException("Invalid type of Aircraft, please verify the scenario file with the allowed types");
        }

        return flyable;
    }
    
}