package observers;

import core.WeatherObserver;
import domain.WeatherData;

public class AlertService implements WeatherObserver {
    private final String channel;
    public AlertService(String channel) { this.channel = channel; }
    @Override public void update(WeatherData data) {
        boolean severe = data.toString().contains("wind=") || false; // простая заглушка
        // Лучше анализировать поля WeatherData, если добавишь геттеры.
        System.out.println("[ALERT " + channel + "] " + (severe ? "Severe: " : "OK ") + data);
    }
}
