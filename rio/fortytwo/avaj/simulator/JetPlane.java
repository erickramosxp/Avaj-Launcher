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
                latitude = safeAdd(latitude, 10);
                height = height + 2;
                Logger.getInstance().log(this + ": It's sunny, time to break the sound barrier.");
            }
            case "RAIN" -> {
                latitude = safeAdd(latitude, 5);
                Logger.getInstance().log(this + ": It's raining. Better watch out for lightings.");
            }
            case "FOG" -> {
                latitude = safeAdd(latitude, 1);
                Logger.getInstance().log(this + ": Warning: zero visibility, radar is our best friend.");
            }
            case "SNOW" -> {
                height = height - 7;
                Logger.getInstance().log(this + ": OMG! Winter is coming!");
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