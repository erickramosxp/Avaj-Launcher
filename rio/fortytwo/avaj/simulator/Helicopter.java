package rio.fortytwo.avaj.simulator;

import rio.fortytwo.avaj.simulator.Aircraft;
import rio.fortytwo.avaj.simulator.Coordinates;

public class Helicopter extends Aircraft {


    public Helicopter(long p_id, String p_name, Coordinates p_coordinate) {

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
                longitude = safeAdd(longitude, 10);
                height = height + 2;
                Logger.getInstance().log(this + ": This is hot.");
            }
            case "RAIN" -> {
                longitude = safeAdd(longitude, 5);
                Logger.getInstance().log(this + ": It's raining cats and dogs! Turn on the windshield wipers!");
            }
            case "FOG" -> {
                longitude = safeAdd(longitude, 1);
                Logger.getInstance().log(this + ": Can't see through this fog, flying by faith now.");
            }
            case "SNOW" -> {
                height = height - 12;
                Logger.getInstance().log(this + ": My rotor is going to freeze!");
            }
        }
        Coordinates newCoordinates = new Coordinates(longitude, latitude, height);
        this.coordinates = newCoordinates;
        if (height <= 0) {
            Logger.getInstance().log(this + " landing.");
            this.weatherTower.unregister(this);
        }
    }

}