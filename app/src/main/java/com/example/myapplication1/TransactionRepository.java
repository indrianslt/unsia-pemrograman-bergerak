package com.example.myapplication1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TransactionRepository {

    private static TransactionRepository instance;

    private final List<Transaction> transactions = new ArrayList<>();

    private TransactionRepository() {
    }

    public static synchronized TransactionRepository getInstance() {
        if (instance == null) {
            instance = new TransactionRepository();
        }
        return instance;
    }

    public synchronized void add(Transaction transaction) {
        transactions.add(0, transaction);
    }

    public synchronized List<Transaction> getAll() {
        return Collections.unmodifiableList(new ArrayList<>(transactions));
    }

    public synchronized long getTotalIncome() {
        long total = 0;
        for (Transaction t : transactions) {
            if (t.isIncome()) total += t.getAmount();
        }
        return total;
    }

    public synchronized long getTotalExpense() {
        long total = 0;
        for (Transaction t : transactions) {
            if (!t.isIncome()) total += t.getAmount();
        }
        return total;
    }

    public long getBalance() {
        return getTotalIncome() - getTotalExpense();
    }

    public synchronized Map<String, Long> getExpenseByCategory() {
        Map<String, Long> result = new LinkedHashMap<>();
        for (Transaction t : transactions) {
            if (t.isIncome()) continue;
            Long current = result.get(t.getCategory());
            result.put(t.getCategory(), (current == null ? 0 : current) + t.getAmount());
        }
        return result;
    }
}
