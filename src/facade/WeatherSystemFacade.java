package facade;

import core.WeatherObserver;
import core.WeatherStation;
import domain.WeatherData;
import factory.ObserverFactory;
import factory.StrategyFactory;
import strategy.UpdateStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class WeatherSystemFacade {

    private final Scanner sc;
    private final WeatherStation station;
    private UpdateStrategy strategy;

    // Локальный список для удобного вывода/поиска по имени
    private final List<WeatherObserver> registered = new ArrayList<>();

    public WeatherSystemFacade(Scanner sc, UpdateStrategy initialStrategy) {
        this.sc = sc;
        this.strategy = initialStrategy;
        this.station = new WeatherStation(initialStrategy);
    }

    // --- Strategy control ---
    public void setStrategy(String name) {
        this.strategy = StrategyFactory.create(name, sc);
        station.setStrategy(strategy);
        System.out.println("Strategy set: " + name);
    }

    // --- Observer control ---
    public void addObserver(String type, String idOrUser) {
        WeatherObserver o = ObserverFactory.create(type, idOrUser);
        station.register(o);
        registered.add(o);
        System.out.println("Observer added: " + displayName(o));
    }

    public void listObservers() {
        if (registered.isEmpty()) {
            System.out.println("No observers registered.");
            return;
        }
        for (WeatherObserver o : registered) {
            System.out.println("- " + displayName(o));
        }
    }

    public void removeObserverByExactName(String exact) {
        Optional<WeatherObserver> target = registered.stream()
                .filter(o -> displayName(o).equalsIgnoreCase(exact))
                .findFirst();
        if (target.isPresent()) {
            station.unregister(target.get());
            registered.remove(target.get());
            System.out.println("Removed: " + exact);
        } else {
            System.out.println("Observer not found: " + exact);
        }
    }

    // --- Data flow ---
    public void updateOnce() {
        station.updateWeather(); // берёт данные через текущую стратегию и уведомляет всех
    }

    public void showLast() {
        WeatherData d = station.getLastData();
        System.out.println(d == null ? "No data yet." : d.toString());
    }

    // помощник для человекочитаемого имени
    private String displayName(WeatherObserver o) {
        // большинство твоих наблюдателей имеют информативный toString()
        return o.getClass().getSimpleName();
    }
}
