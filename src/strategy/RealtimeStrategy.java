package strategy;

import domain.WeatherData;
import java.util.concurrent.ThreadLocalRandom;

public class RealtimeStrategy implements UpdateStrategy {
    @Override public String name() { return "realtime"; }

    @Override
    public WeatherData fetch() {
        var r = ThreadLocalRandom.current();
        double t = r.nextDouble(-20, 40);
        double h = r.nextInt(20, 90);
        double p = r.nextInt(980, 1040);
        return new WeatherData(t, h, p);
    }
}
