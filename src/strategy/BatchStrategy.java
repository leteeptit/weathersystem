package strategy;

import domain.WeatherData;
import java.util.concurrent.ThreadLocalRandom;

public class BatchStrategy implements UpdateStrategy {
    private int counter = 0;

    @Override public String name() { return "batch"; }

    @Override
    public WeatherData fetch() {
        counter++;
        var r = ThreadLocalRandom.current();
        double t = 18 + r.nextGaussian() * 3;
        double h = Math.max(20, Math.min(95, Math.round(55 + r.nextGaussian() * 10)));
        double p = 1005 + r.nextInt(-10, 11);
        return new WeatherData(t, h, p);
    }
}
