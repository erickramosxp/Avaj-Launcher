package rio.fortytwo.avaj.simulator;

import rio.fortytwo.avaj.simulator.Coordinates;
import rio.fortytwo.avaj.simulator.Flyable;
import rio.fortytwo.avaj.simulator.WeatherTower;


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