package rio.fortytwo.avaj.simulator;

import rio.fortytwo.avaj.simulator.WeatherTower;

public interface Flyable {

    abstract void updateConditions();
    void registerTower(WeatherTower p_tower);
}