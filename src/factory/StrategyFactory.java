package factory;

import strategy.*;
import java.util.Scanner;

public class StrategyFactory {
    public static UpdateStrategy create(String name, Scanner sc) {
        String n = name == null ? "" : name.toLowerCase();
        return switch (n) {
            case "realtime" -> new RealtimeStrategy();
            case "batch"    -> new BatchStrategy();
            case "manual"   -> new ManualInputStrategy(sc);
            default -> throw new IllegalArgumentException("Unknown strategy: " + name);
        };
    }
}
