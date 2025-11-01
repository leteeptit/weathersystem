package strategy;

import domain.WeatherData;

public interface UpdateStrategy {
    String name();
    WeatherData fetch();
}
