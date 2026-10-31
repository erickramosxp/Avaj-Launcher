package rio.fortytwo.avaj.simulator;

import rio.fortytwo.avaj.simulator.Coordinates;
import rio.fortytwo.avaj.simulator.Tower;

public class WeatherTower extends Tower {

    WeatherProvider weatherProvider;

    public String getWeather(Coordinates p_coordinates) {

        weatherProvider = WeatherProvider.getInstance();
        
        String weather = weatherProvider.getCurrentWeather(p_coordinates);
        return weather;
    }

    public void changeWeather() {
        this.conditionsChanged();
    }
    
}