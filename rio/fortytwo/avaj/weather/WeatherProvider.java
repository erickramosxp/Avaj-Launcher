package rio.fortytwo.avaj.weather;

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

        long sum = (long) p_coordinates.getHeight() + (long) p_coordinates.getLatitude() + (long) p_coordinates.getLongitude();
        
        return weather[(int)(sum % 4)];
    }

}