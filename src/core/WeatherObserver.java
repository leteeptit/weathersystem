package core;

import domain.WeatherData;

public interface WeatherObserver {
    void update(WeatherData data);
}
