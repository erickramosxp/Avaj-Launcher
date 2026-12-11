package rio.fortytwo.avaj.simulator;

import rio.fortytwo.avaj.simulator.Coordinates;
import rio.fortytwo.avaj.simulator.Flyable;
import rio.fortytwo.avaj.weather.WeatherTower;


public abstract class Aircraft implements Flyable {

    protected long id;
    protected String name;
    protected Coordinates coordinates;
    protected WeatherTower weatherTower;

    protected Aircraft(long p_id,String p_name, Coordinates p_coordinates) {
        this.name = p_name;
        this.coordinates = p_coordinates;
        this.id = p_id;
    }

    protected int safeAdd(int value, int delta) {
        long nb = (long) value + delta;

        if (nb > Integer.MAX_VALUE)
            nb = Integer.MAX_VALUE;

        return (int) nb;
    }

    @Override
    public void registerTower(WeatherTower p_tower) {
        this.weatherTower = p_tower;
        this.weatherTower.register(this);
    };

    @Override
    public String toString() {

        return this.getClass().getSimpleName() + "#" + this.name + "(" + this.id + ")";
    }
}