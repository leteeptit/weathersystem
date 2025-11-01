package strategy;

import domain.WeatherData;
import java.util.Scanner;

public class ManualInputStrategy implements UpdateStrategy {
    private final Scanner sc;
    public ManualInputStrategy(Scanner sc) { this.sc = sc; }

    @Override public String name() { return "manual"; }

    @Override
    public WeatherData fetch() {
        System.out.print("Temperature (°C): "); double t = readDouble();
        System.out.print("Humidity (%): ");      double h = readDouble();
        System.out.print("Pressure (hPa): ");     double p = readDouble();
        return new WeatherData(t, h, p);
    }

    private double readDouble() {
        while (!sc.hasNextDouble()) { sc.next(); System.out.print("> "); }
        return sc.nextDouble();
    }
}
