package rio.fortytwo.avaj.simulator;

import rio.fortytwo.avaj.weather.WeatherTower;

public interface Flyable {

    abstract void updateConditions();
    void registerTower(WeatherTower p_tower);
}