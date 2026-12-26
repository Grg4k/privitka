package model;

public final class Request {
    private final int id;
    private final Book book;
    private boolean fulfilled;

    public Request(int id, Book book) {
        this.id = id;
        this.book = book;
        this.fulfilled = false;
    }

    public int getId() { return id; }
    public Book getBook() { return book; }
    public boolean isFulfilled() { return fulfilled; }
    public void fulfil() { this.fulfilled = true; }
}