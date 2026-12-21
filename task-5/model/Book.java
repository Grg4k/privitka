package model;

import java.util.Objects;

public final class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private double price;
    private BookStatus status;

    public Book(String isbn, String title, String author, double price) {
        this.isbn = Objects.requireNonNull(isbn, "isbn");
        this.title = Objects.requireNonNull(title, "title");
        this.author = Objects.requireNonNull(author, "author");
        if (price < 0) throw new IllegalArgumentException("Price < 0");
        this.price = price;
        this.status = BookStatus.IN_STOCK;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public double getPrice() { return price; }
    public BookStatus getStatus() { return status; }
    public void setPrice(double price) { this.price = price; }
    public boolean isAvailable() { return status == BookStatus.IN_STOCK; }
    public void restock() { this.status = BookStatus.IN_STOCK; }
    public void writeOff() { this.status = BookStatus.OUT_OF_STOCK; }
}