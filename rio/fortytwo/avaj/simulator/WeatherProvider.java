package rio.fortytwo.avaj.simulator;

import java.util.Arrays;

import rio.fortytwo.avaj.simulator.Coordinates;

public class WeatherProvider {

    private String[] weather = Arrays.stream(Weather.values())
                                .map(Enum::name)
                                .toArray(String[]::new);

    private static WeatherProvider weatherProviderInstance;

    private WeatherProvider() {

    }

    public static WeatherProvider getInstance() {

        if (weatherProviderInstance == null)
            weatherProviderInstance = new WeatherProvider();

        return weatherProviderInstance;
    }

    public String getCurrentWeather(Coordinates p_coordinates) {

        int sum = p_coordinates.getHeight() + p_coordinates.getLatitude() + p_coordinates.getLongitude();
        
        return weather[sum % 4];
    }

}