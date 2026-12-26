package view;

import controller.CommandFactory;
import java.util.Scanner;

public class ConsoleView {
    private final CommandFactory factory = new CommandFactory();
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            for (MenuOption opt : MenuOption.values()) {
                System.out.println(opt.ordinal() + ". " + opt.getDescription());
            }
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                factory.getCommand(MenuOption.values()[choice]).execute();
            } catch (Exception e) {
                System.out.println("Ошибка ввода");
            }
        }
    }
}