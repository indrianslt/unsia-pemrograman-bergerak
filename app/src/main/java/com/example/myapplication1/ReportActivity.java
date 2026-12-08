package com.example.myapplication1;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.Map;

public class ReportActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdgeHelper.enableWithDarkAppBar(this);
        setContentView(R.layout.activity_report);
        EdgeToEdgeHelper.applyInsets(findViewById(R.id.reportRoot), findViewById(R.id.appBar));

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        bindReport();
    }

    private void bindReport() {
        TransactionRepository repo = TransactionRepository.getInstance();

        ((TextView) findViewById(R.id.tvReportIncome)).setText(
                getString(R.string.report_income_format, MoneyFormat.rupiah(repo.getTotalIncome())));
        ((TextView) findViewById(R.id.tvReportExpense)).setText(
                getString(R.string.report_expense_format, MoneyFormat.rupiah(repo.getTotalExpense())));
        ((TextView) findViewById(R.id.tvReportBalance)).setText(
                getString(R.string.report_balance_format, MoneyFormat.rupiah(repo.getBalance())));
        ((TextView) findViewById(R.id.tvReportCount)).setText(
                getString(R.string.label_transaction_count, repo.getAll().size()));

        Map<String, Long> byCategory = repo.getExpenseByCategory();
        TextView tvCategories = findViewById(R.id.tvReportCategories);
        if (byCategory.isEmpty()) {
            tvCategories.setText(R.string.report_no_expense);
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Long> entry : byCategory.entrySet()) {
            if (sb.length() > 0) sb.append('\n');
            sb.append(getString(R.string.report_category_line,
                    entry.getKey(), MoneyFormat.rupiah(entry.getValue())));
        }
        tvCategories.setText(sb);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
