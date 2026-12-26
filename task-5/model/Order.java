package model;

import java.util.ArrayList;
import java.util.List;

public final class Order {
    private final int id;
    private final List<Book> items = new ArrayList<>();
    private OrderStatus status = OrderStatus.NEW;

    public Order(int id) { this.id = id; }

    public int getId() { return id; }
    public OrderStatus getStatus() { return status; }
    public List<Book> getItems() { return new ArrayList<>(items); }

    public void addItem(Book book) { items.add(book); }
    public void complete() {
        if (status == OrderStatus.CANCELLED) throw new IllegalStateException("Заказ отменен");
        status = OrderStatus.DONE;
    }
    public void cancel() {
        if (status == OrderStatus.DONE) throw new IllegalStateException("Заказ уже выполнен");
        status = OrderStatus.CANCELLED;
    }
}