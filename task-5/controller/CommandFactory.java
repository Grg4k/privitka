package controller;

import model.BookStore;
import view.MenuOption;
import java.util.Scanner;

public class CommandFactory {
    private final BookStore store = BookStore.getInstance();
    private final Scanner scanner = new Scanner(System.in);

    public Command getCommand(MenuOption option) {
        return switch (option) {
            case SHOW_CATALOG -> () -> {
                var orders = store.getOrders();
                if (orders.isEmpty()) {
                    System.out.println("Список заказов пуст.");
                } else {
                    orders.forEach(System.out::println);
                }
            };
            case EXIT -> () -> System.exit(0);
            default -> () -> System.out.println("Функционал в разработке");
        };
    }
}