package app;

import facade.WeatherSystemFacade;
import strategy.UpdateStrategy;
import factory.StrategyFactory;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, "UTF-8");

        // начальная стратегия: realtime
        UpdateStrategy initial = StrategyFactory.create("realtime", sc);
        WeatherSystemFacade facade = new WeatherSystemFacade(sc, initial);

        // дефолтные наблюдатели для демонстрации
        facade.addObserver("phone", "Alice");
        facade.addObserver("web", "dashboard-1");
        facade.addObserver("alert", "SMS");

        boolean run = true;
        while (run) {
            System.out.println("\n=== Weather System ===");
            System.out.println("1) Switch strategy [realtime|batch|manual]");
            System.out.println("2) Add observer [phone|web|alert]");
            System.out.println("3) List observers");
            System.out.println("4) Update now");
            System.out.println("5) Show last data");
            System.out.println("6) Remove observer by exact name");
            System.out.println("0) Exit");
            System.out.print("> ");

            String cmd = sc.next().trim();
            switch (cmd) {
                case "1" -> {
                    System.out.print("Strategy: ");
                    String name = sc.next().trim();
                    facade.setStrategy(name);
                }
                case "2" -> {
                    System.out.print("Type [phone|web|alert]: ");
                    String type = sc.next().trim();
                    System.out.print("Id/User (one word): ");
                    String id = sc.next().trim();
                    facade.addObserver(type, id);
                }
                case "3" -> facade.listObservers();
                case "4" -> facade.updateOnce();
                case "5" -> facade.showLast();
                case "6" -> {
                    System.out.print("Exact class name to remove (e.g., PhoneDisplay): ");
                    sc.nextLine(); // flush
                    String name = sc.nextLine().trim();
                    facade.removeObserverByExactName(name);
                }
                case "0" -> run = false;
                default -> System.out.println("Unknown command.");
            }
        }
        sc.close();
    }
}
