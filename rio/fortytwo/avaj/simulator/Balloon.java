package rio.fortytwo.avaj.simulator;

import rio.fortytwo.avaj.simulator.Aircraft;
import rio.fortytwo.avaj.simulator.Coordinates;

public class Balloon extends Aircraft  {


    public Balloon(long p_id, String p_name, Coordinates p_coordinate) {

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
                longitude = safeAdd(longitude, 2);
                height = height + 4;
                Logger.getInstance().log(this + ": Let's enjoy the good weather and take some pics.");
            }
            case "RAIN" -> {
                height = height - 5;
                Logger.getInstance().log(this + ": Damn you rain! You messed up my balloon.");
            }
            case "FOG" -> {
                height = height - 3;
                Logger.getInstance().log(this + ": Foggy as hell, hope we don't hit a bird.");
            }
            case "SNOW" -> {
                height = height - 15;
                Logger.getInstance().log(this + ": It's snowing. We're gonna crash.");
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