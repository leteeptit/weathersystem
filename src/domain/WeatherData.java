package domain;

public class WeatherData {
    private final double temperature;
    private final double humidity;
    private final double pressure;

    public WeatherData(double temperature, double humidity, double pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
    }

    @Override
    public String toString() {
        return String.format("Temp: %.1f°C | Humidity: %.1f%% | Pressure: %.1f hPa",
                temperature, humidity, pressure);
    }
}
