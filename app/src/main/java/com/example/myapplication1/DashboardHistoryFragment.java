package com.example.myapplication1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DashboardHistoryFragment extends Fragment {

    private TransactionAdapter adapter;
    private TextView tvEmpty;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard_history, container, false);
        tvEmpty = view.findViewById(R.id.tvHistoryEmpty);
        RecyclerView recyclerView = view.findViewById(R.id.rvHistory);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new TransactionAdapter();
        recyclerView.setAdapter(adapter);
        refreshHistory();
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshHistory();
    }

    private void refreshHistory() {
        if (adapter == null || tvEmpty == null) {
            return;
        }
        List<Transaction> transactions = TransactionRepository.getInstance().getAll();
        adapter.setItems(transactions);
        tvEmpty.setVisibility(transactions.isEmpty() ? View.VISIBLE : View.GONE);
    }
}
