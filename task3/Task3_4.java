package task3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Task3_4 {
    public static void main(String[] args) {
        BookStore store = new BookStore();

        Book clean  = new Book("111", "Чистый код", "Robert C. Martin", 1250.0);
        Book refact = new Book("222", "Рефакторинг", "Martin Fowler", 1500.0);
        Book ddd    = new Book("333", "Domain-Driven Design", "Eric Evans", 1800.0);
        store.addBook(clean);
        store.addBook(refact);
        store.addBook(ddd);
        System.out.println("Каталог: три книги добавлены");

        store.writeOffBook("222");
        System.out.println("Списали книгу 222, в наличии = " + store.getBook("222").isAvailable());

        Request manual = store.createRequest("222");
        System.out.println("Создан вручную " + manual);

        Order order1 = store.createOrder(Arrays.asList("111", "222"));
        System.out.println("Создан " + order1);
        System.out.println("Открытых запросов на 222: " + countRequestsOn(store, "222"));

        try {
            store.completeOrder(order1.getId());
            System.out.println("ОШИБКА: завершился без книги");
        } catch (IllegalStateException e) {
            System.out.println("Запрет завершения сработал: " + e.getMessage());
        }

        store.addBooksToStock("222");
        System.out.println("Пополнили склад 222, открытых запросов: "
                + store.getOpenRequests().size());
        System.out.println("Книга 222 в наличии = " + store.getBook("222").isAvailable());

        store.completeOrder(order1.getId());
        System.out.println("Заказ завершён, статус = "
                + store.getOrder(order1.getId()).getStatus());

        Order order2 = store.createOrder(Arrays.asList("333"));
        store.cancelOrder(order2.getId());
        System.out.println("Заказ#" + order2.getId() + " отменён, статус = "
                + store.getOrder(order2.getId()).getStatus());

        double oldPrice = store.getBook("111").getPrice();
        store.getBook("111").setPrice(999.0);
        System.out.println("Цена '111': " + oldPrice + " -> "
                + store.getBook("111").getPrice());

        try {
            store.cancelOrder(order1.getId());
            System.out.println("ОШИБКА: отменили выполненный");
        } catch (IllegalStateException e) {
            System.out.println("Запрет отмены выполненного: " + e.getMessage());
        }

        System.out.println("\nИтог:");
        for (Order o : store.getOrders()) System.out.println("  " + o);
    }

    private static int countRequestsOn(BookStore store, String isbn) {
        int count = 0;
        for (Request request : store.getOpenRequests()) {
            if (request.getBook().getIsbn().equals(isbn)) count++;
        }
        return count;
    }
}

enum OrderStatus { NEW, DONE, CANCELLED }

class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private double price;
    private boolean inStock = true;

    Book(String isbn, String title, String author, double price) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        if (price < 0) throw new IllegalArgumentException("Цена < 0");
        this.price = price;
    }

    String getIsbn() { return isbn; }
    String getTitle() { return title; }
    String getAuthor() { return author; }
    double getPrice() { return price; }

    void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Цена < 0");
        this.price = price;
    }

    boolean isAvailable() { return inStock; }
    void restock() { inStock = true; }
    void writeOff() { inStock = false; }

    @Override
    public String toString() {
        return "Book{" + isbn + ", \"" + title + "\", "
                + (inStock ? "IN_STOCK" : "OUT_OF_STOCK") + "}";
    }
}

class Request {
    private final int id;
    private final Book book;
    private boolean fulfilled;

    Request(int id, Book book) {
        this.id = id;
        this.book = book;
    }

    int getId() { return id; }
    Book getBook() { return book; }
    boolean isFulfilled() { return fulfilled; }
    void fulfil() { fulfilled = true; }

    @Override
    public String toString() {
        return "Request#" + id + "(" + book.getTitle() + ", "
                + (fulfilled ? "выполнен" : "открыт") + ")";
    }
}

class Order {
    private final int id;
    private final List<Book> items = new ArrayList<>();
    private final List<Request> pendingRequests = new ArrayList<>();
    private OrderStatus status = OrderStatus.NEW;

    Order(int id) { this.id = id; }

    int getId() { return id; }
    OrderStatus getStatus() { return status; }
    List<Book> getItems() { return items; }
    List<Request> getPendingRequests() { return pendingRequests; }

    void addItem(Book book, boolean needsRequest, Request request) {
        if (status != OrderStatus.NEW)
            throw new IllegalStateException("Изменять можно только новый заказ");
        items.add(book);
        if (needsRequest && request != null) pendingRequests.add(request);
    }

    boolean canComplete() {
        if (status != OrderStatus.NEW) return false;
        for (Request request : pendingRequests) {
            if (!request.isFulfilled()) return false;
        }
        return true;
    }

    void complete() {
        if (!canComplete())
            throw new IllegalStateException(
                    "Заказ#" + id + " нельзя завершить: есть невыполненные запросы на книги");
        status = OrderStatus.DONE;
    }

    void cancel() {
        if (status == OrderStatus.DONE)
            throw new IllegalStateException("Выполненный заказ нельзя отменить");
        status = OrderStatus.CANCELLED;
    }

    @Override
    public String toString() {
        return "Order#" + id + " {items=" + items.size()
                + ", pendingRequests=" + pendingRequests.size()
                + ", status=" + status + "}";
    }
}

class BookStore {
    private final Map<String, Book> catalogue = new HashMap<>();
    private final List<Order> orders = new ArrayList<>();
    private final List<Request> requests = new ArrayList<>();
    private int nextOrderId = 1;
    private int nextRequestId = 1;

    void addBook(Book book) {
        if (catalogue.containsKey(book.getIsbn()))
            throw new IllegalArgumentException("Книга уже есть: " + book.getIsbn());
        catalogue.put(book.getIsbn(), book);
    }

    Book getBook(String isbn) {
        Book book = catalogue.get(isbn);
        if (book == null) throw new IllegalArgumentException("Нет такой книги: " + isbn);
        return book;
    }

    void writeOffBook(String isbn) {
        Book book = getBook(isbn);
        if (!book.isAvailable()) throw new IllegalStateException("Уже отсутствует: " + isbn);
        book.writeOff();
    }

    void addBooksToStock(String isbn) {
        Book book = getBook(isbn);
        book.restock();
        for (Request request : requests) {
            if (request.getBook() == book && !request.isFulfilled()) {
                request.fulfil();
            }
        }
    }

    Request createRequest(String isbn) {
        Book book = getBook(isbn);
        if (book.isAvailable()) throw new IllegalStateException("Книга в наличии: " + isbn);
        Request request = new Request(nextRequestId++, book);
        requests.add(request);
        return request;
    }

    List<Request> getOpenRequests() {
        List<Request> open = new ArrayList<>();
        for (Request request : requests) {
            if (!request.isFulfilled()) open.add(request);
        }
        return open;
    }

    Order createOrder(List<String> isbns) {
        if (isbns == null || isbns.isEmpty())
            throw new IllegalArgumentException("Пустой заказ");
        Order order = new Order(nextOrderId++);
        for (String isbn : isbns) {
            Book book = getBook(isbn);
            Request request = null;
            if (!book.isAvailable()) {
                request = new Request(nextRequestId++, book);
                requests.add(request);
            }
            order.addItem(book, !book.isAvailable(), request);
        }
        orders.add(order);
        return order;
    }

    Order getOrder(int id) {
        for (Order order : orders) {
            if (order.getId() == id) return order;
        }
        throw new IllegalArgumentException("Нет заказа #" + id);
    }

    void cancelOrder(int id) { getOrder(id).cancel(); }
    void completeOrder(int id) { getOrder(id).complete(); }
    List<Order> getOrders() { return new ArrayList<>(orders); }
}