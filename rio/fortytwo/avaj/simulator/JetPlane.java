package rio.fortytwo.avaj.simulator;

import rio.fortytwo.avaj.simulator.Aircraft;
import rio.fortytwo.avaj.simulator.Coordinates;

public class JetPlane extends Aircraft {

    public JetPlane(long p_id, String p_name, Coordinates p_coordinate) {

        super(p_id, p_name, p_coordinate);
    }

    @Override
    public void updateConditions() {


        String weather = weatherTower.getWeather(this.coordinates);
        int height = this.coordinates.getHeight();
        int latitude = this.coordinates.getLatitude();
        int longitude = this.coordinates.getLongitude();

        
        switch (weather) {
            case "SUN" -> {
                latitude = latitude + 10;
                height = height + 2;
            }
            case "RAIN" -> {
                latitude = latitude + 5;
            }
            case "FOG" -> {
                latitude = latitude + 1;
            }
            case "SNOW" -> {
                height = height - 7;
            }
        }
        Coordinates newCoordinates = new Coordinates(longitude, latitude, height);
        this.coordinates = newCoordinates;
    }

    @Override
    public void registerTower(WeatherTower p_tower) {
        this.weatherTower = p_tower;
    };
}