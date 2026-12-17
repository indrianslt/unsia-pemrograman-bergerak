package com.example.myapplication1;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DashboardTransactionsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard_transactions, container, false);
        view.findViewById(R.id.btnAddIncome).setOnClickListener(v ->
                openTransactionForm(Transaction.TYPE_INCOME));
        view.findViewById(R.id.btnAddExpense).setOnClickListener(v ->
                openTransactionForm(Transaction.TYPE_EXPENSE));
        return view;
    }

    private void openTransactionForm(int type) {
        Intent intent = new Intent(requireContext(), TransactionFormActivity.class);
        intent.putExtra(TransactionFormActivity.EXTRA_TYPE, type);
        startActivity(intent);
    }
}
