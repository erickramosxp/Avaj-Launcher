package rio.fortytwo.avaj.simulator;

import java.util.List;
import java.util.ArrayList;
import rio.fortytwo.avaj.simulator.Flyable;
import rio.fortytwo.avaj.simulator.Logger;

public class Tower {
    
    private List<Flyable> observers = new ArrayList<Flyable>();

    public void register(Flyable p_flyable){
        observers.add(p_flyable);
        Logger.getInstance().log("Tower says: " + p_flyable + " registered to weather tower.");
    }

    public void unregister(Flyable p_flyable) {
        observers.remove(p_flyable);
        Logger.getInstance().log("Tower says: " + p_flyable + " unregistered from weather tower.");
    }

    protected void conditionChanged() {

        List<Flyable> currenList = new ArrayList<>(observers);
        for (Flyable flyable : currenList) {
            flyable.updateConditions();
        }
    }
}