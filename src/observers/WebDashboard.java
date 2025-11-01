package observers;

import core.WeatherObserver;
import domain.WeatherData;

public class WebDashboard implements WeatherObserver {
    private final String id;
    public WebDashboard(String id) { this.id = id; }
    @Override public void update(WeatherData data) {
        System.out.println("[WEB] #" + id + " ← " + data);
    }
}
