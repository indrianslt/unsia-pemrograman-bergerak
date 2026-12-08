package com.example.myapplication1;

public class Transaction {

    public static final int TYPE_INCOME = 1;
    public static final int TYPE_EXPENSE = 2;

    private final int type;
    private final long amount;
    private final String category;
    private final String note;
    private final long timestamp;

    public Transaction(int type, long amount, String category, String note, long timestamp) {
        this.type = type;
        this.amount = amount;
        this.category = category;
        this.note = note;
        this.timestamp = timestamp;
    }

    public int getType() {
        return type;
    }

    public boolean isIncome() {
        return type == TYPE_INCOME;
    }

    public long getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getNote() {
        return note;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
