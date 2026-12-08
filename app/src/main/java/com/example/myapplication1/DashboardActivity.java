package com.example.myapplication1;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class DashboardActivity extends AppCompatActivity implements View.OnClickListener {

    public static final String EXTRA_USERNAME = "USERNAME";

    private TextView tvTotalBalance;
    private TextView tvTotalIncome;
    private TextView tvTotalExpense;

    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdgeHelper.enableWithDarkAppBar(this);
        setContentView(R.layout.activity_dashboard);
        EdgeToEdgeHelper.applyInsets(findViewById(R.id.dashboardRoot), findViewById(R.id.appBar));

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        username = getIntent().getStringExtra(EXTRA_USERNAME);
        if (TextUtils.isEmpty(username)) {
            username = getString(R.string.default_username);
        }
        TextView tvGreeting = findViewById(R.id.tvGreeting);
        tvGreeting.setText(getString(R.string.greeting_format, username));

        tvTotalBalance = findViewById(R.id.tvTotalBalance);
        tvTotalIncome = findViewById(R.id.tvTotalIncome);
        tvTotalExpense = findViewById(R.id.tvTotalExpense);

        findViewById(R.id.cardIncome).setOnClickListener(this);
        findViewById(R.id.cardExpense).setOnClickListener(this);
        findViewById(R.id.cardHistory).setOnClickListener(this);
        findViewById(R.id.cardReport).setOnClickListener(this);
        FloatingActionButton fab = findViewById(R.id.fabAddTransaction);
        fab.setOnClickListener(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshSummary();
    }

    private void refreshSummary() {
        TransactionRepository repo = TransactionRepository.getInstance();
        tvTotalBalance.setText(MoneyFormat.rupiah(repo.getBalance()));
        tvTotalIncome.setText(MoneyFormat.rupiah(repo.getTotalIncome()));
        tvTotalExpense.setText(MoneyFormat.rupiah(repo.getTotalExpense()));
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        Intent intent;

        if (id == R.id.cardIncome) {
            intent = new Intent(this, TransactionFormActivity.class);
            intent.putExtra(TransactionFormActivity.EXTRA_TYPE, Transaction.TYPE_INCOME);
        } else if (id == R.id.cardExpense) {
            intent = new Intent(this, TransactionFormActivity.class);
            intent.putExtra(TransactionFormActivity.EXTRA_TYPE, Transaction.TYPE_EXPENSE);
        } else if (id == R.id.cardHistory) {
            intent = new Intent(this, TransactionHistoryActivity.class);
        } else if (id == R.id.cardReport) {
            intent = new Intent(this, ReportActivity.class);
        } else if (id == R.id.fabAddTransaction) {
            intent = new Intent(this, TransactionFormActivity.class);
        } else {
            return;
        }
        startActivity(intent);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_dashboard, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_profile) {
            Toast.makeText(this, getString(R.string.profile_toast, username),
                    Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_logout) {
            logout();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void logout() {
        Toast.makeText(this, R.string.logout_toast, Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
