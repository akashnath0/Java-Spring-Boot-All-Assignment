package dev.akash.assignment;

public class Transaction {
    private Integer id;
    private String title;
    private double balance;
    private String type;

    public Transaction() {};

    public Transaction(Integer id, String title, double balance, String type) {
        this.id = id;
        this.title = title;
        this.balance = balance;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
