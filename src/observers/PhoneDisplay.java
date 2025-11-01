package observers;

import core.WeatherObserver;
import domain.WeatherData;

public class PhoneDisplay implements WeatherObserver {
    private final String user;
    public PhoneDisplay(String user) { this.user = user; }
    @Override public void update(WeatherData data) {
        System.out.println("[PHONE] " + user + " ← " + data);
    }
}
