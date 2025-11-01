package core;

import domain.WeatherData;
import strategy.UpdateStrategy;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements Subject {
    private final List<WeatherObserver> observers = new ArrayList<>();
    private UpdateStrategy strategy;
    private WeatherData lastData;

    public WeatherStation(UpdateStrategy strategy) { this.strategy = strategy; }

    @Override public void register(WeatherObserver o)   { observers.add(o); }
    @Override public void unregister(WeatherObserver o) { observers.remove(o); }

    @Override public void notifyObservers() {
        for (WeatherObserver o : observers) o.update(lastData);
    }

    @Override public void setStrategy(UpdateStrategy strategy) {
        this.strategy = strategy;
        System.out.println("Strategy switched to: " + strategy.getClass().getSimpleName());
    }

    public void updateWeather() {
        lastData = strategy.fetch();   // ← было fetchData(), должно быть fetch()
        notifyObservers();
    }

    public WeatherData getLastData() { return lastData; }
}
