package model;

import java.util.*;

public final class BookStore {
    private static BookStore instance;
    private final Map<String, Book> catalogue = new LinkedHashMap<>();
    private final List<Order> orders = new ArrayList<>();
    private final List<Request> requests = new ArrayList<>();
    private int nextOrderId = 1;

    private BookStore() {}

    public static synchronized BookStore getInstance() {
        if (instance == null) instance = new BookStore();
        return instance;
    }

    public void addBook(Book book) { catalogue.putIfAbsent(book.getIsbn(), book); }
    
    public Book getBook(String isbn) {
        return Optional.ofNullable(catalogue.get(isbn))
                .orElseThrow(() -> new IllegalArgumentException("Книга не найдена"));
    }

    public void addBooksToStock(String isbn) {
        Book b = getBook(isbn);
        b.restock();
        requests.stream().filter(r -> r.getBook() == b && !r.isFulfilled()).forEach(Request::fulfil);
    }

    public Order createOrder(List<String> isbns) {
        if (isbns == null || isbns.isEmpty()) throw new IllegalArgumentException("Пустой заказ");
        Order order = new Order(nextOrderId++);
        isbns.forEach(isbn -> order.addItem(getBook(isbn)));
        orders.add(order);
        return order;
    }

    public List<Order> getOrders() { return new ArrayList<>(orders); }
}