package com.example.myapplication1;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.ViewHolder> {

    private final List<Transaction> items = new ArrayList<>();

    public void setItems(List<Transaction> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_transaction, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final ImageView ivType;
        private final TextView tvCategory;
        private final TextView tvNote;
        private final TextView tvAmount;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivType = itemView.findViewById(R.id.ivType);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvNote = itemView.findViewById(R.id.tvNote);
            tvAmount = itemView.findViewById(R.id.tvAmount);
        }

        void bind(Transaction t) {
            Context context = itemView.getContext();
            String amount = MoneyFormat.rupiah(t.getAmount());
            String date = MoneyFormat.date(t.getTimestamp());

            tvCategory.setText(t.getCategory());
            tvNote.setText(TextUtils.isEmpty(t.getNote())
                    ? date
                    : context.getString(R.string.item_meta_format, date, t.getNote()));

            if (t.isIncome()) {
                ivType.setImageResource(R.drawable.ic_income);
                tvAmount.setText(context.getString(R.string.amount_income_format, amount));
                tvAmount.setTextColor(ContextCompat.getColor(context, R.color.colorIncome));
            } else {
                ivType.setImageResource(R.drawable.ic_expense);
                tvAmount.setText(context.getString(R.string.amount_expense_format, amount));
                tvAmount.setTextColor(ContextCompat.getColor(context, R.color.colorExpense));
            }
        }
    }
}
