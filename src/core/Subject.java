package core;

import strategy.UpdateStrategy;

public interface Subject {
    void register(WeatherObserver observer);
    void unregister(WeatherObserver observer);
    void notifyObservers();
    void setStrategy(UpdateStrategy strategy);
}
