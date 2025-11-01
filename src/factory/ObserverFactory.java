package factory;

import core.WeatherObserver;
import observers.AlertService;
import observers.PhoneDisplay;
import observers.WebDashboard;

public class ObserverFactory {
    public static WeatherObserver create(String type, String idOrUser) {
        String t = type == null ? "" : type.toLowerCase();
        return switch (t) {
            case "phone" -> new PhoneDisplay(idOrUser);
            case "web"   -> new WebDashboard(idOrUser);
            case "alert" -> new AlertService(idOrUser);
            default -> throw new IllegalArgumentException("Unknown observer type: " + type);
        };
    }
}
