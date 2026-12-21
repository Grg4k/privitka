package view;

public enum MenuOption {
    SHOW_CATALOG("Показать заказы"),
    EXIT("Выход");

    private final String description;
    MenuOption(String description) { this.description = description; }
    public String getDescription() { return description; }
}