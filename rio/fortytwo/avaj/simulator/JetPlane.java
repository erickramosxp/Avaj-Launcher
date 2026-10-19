package rio.fortytwo.avaj.simulator;

import rio.fortytwo.avaj.simulator.Aircraft;
import rio.fortytwo.avaj.simulator.Coordinates;

public class JetPlane extends Aircraft {

    public JetPlane(long p_id, String p_name, Coordinates p_coordinate) {

        super(p_id, p_name, p_coordinate);
    }

    @Override
    public void updateConditions() {
        
    }

    @Override
    public void registerTower(WeatherTower p_tower) {

    };
}