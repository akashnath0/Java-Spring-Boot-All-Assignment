package DTO;

public class PublicationSummary {

    private long totalBooks;
    private int totalAvailableCopies;

    public PublicationSummary(long totalBooks, int totalAvailableCopies) {
        this.totalBooks = totalBooks;
        this.totalAvailableCopies = totalAvailableCopies;
    }

    public long getTotalBooks() {
        return totalBooks;
    }

    public int getTotalAvailableCopies() {
        return totalAvailableCopies;
    }
}
