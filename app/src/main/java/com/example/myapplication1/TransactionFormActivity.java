package com.example.myapplication1;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class TransactionFormActivity extends AppCompatActivity {

    public static final String EXTRA_TYPE = "TRANSACTION_TYPE";

    private RadioGroup rgType;
    private EditText etAmount;
    private Spinner spCategory;
    private EditText etNote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdgeHelper.enableWithDarkAppBar(this);
        setContentView(R.layout.activity_transaction_form);
        EdgeToEdgeHelper.applyInsets(findViewById(R.id.formRoot), findViewById(R.id.appBar));

        rgType = findViewById(R.id.rgType);
        etAmount = findViewById(R.id.etAmount);
        spCategory = findViewById(R.id.spCategory);
        etNote = findViewById(R.id.etNote);
        Button btnSave = findViewById(R.id.btnSave);

        int presetType = getIntent().getIntExtra(EXTRA_TYPE, 0);
        setupToolbar(presetType);

        if (presetType == Transaction.TYPE_EXPENSE || presetType == Transaction.TYPE_INCOME) {
            rgType.check(presetType == Transaction.TYPE_EXPENSE ? R.id.rbExpense : R.id.rbIncome);
            setRadioGroupEnabled(false);
        }

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.transaction_categories, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategory.setAdapter(adapter);

        btnSave.setOnClickListener(v -> saveTransaction());
    }

    private void setRadioGroupEnabled(boolean enabled) {
        for (int i = 0; i < rgType.getChildCount(); i++) {
            rgType.getChildAt(i).setEnabled(enabled);
        }
    }

    private void setupToolbar(int presetType) {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
            if (presetType == Transaction.TYPE_INCOME) {
                actionBar.setTitle(R.string.title_income_form);
            } else if (presetType == Transaction.TYPE_EXPENSE) {
                actionBar.setTitle(R.string.title_expense_form);
            } else {
                actionBar.setTitle(R.string.title_transaction_form);
            }
        }
    }

    private void saveTransaction() {
        String amountText = etAmount.getText().toString().trim();
        long amount;
        try {
            amount = TextUtils.isEmpty(amountText) ? 0 : Long.parseLong(amountText);
        } catch (NumberFormatException e) {
            amount = 0;
        }
        if (amount <= 0) {
            etAmount.setError(getString(R.string.error_amount_empty));
            etAmount.requestFocus();
            return;
        }

        int type = rgType.getCheckedRadioButtonId() == R.id.rbExpense
                ? Transaction.TYPE_EXPENSE
                : Transaction.TYPE_INCOME;
        String category = spCategory.getSelectedItem().toString();
        String note = etNote.getText().toString().trim();

        TransactionRepository.getInstance().add(
                new Transaction(type, amount, category, note, System.currentTimeMillis()));

        Toast.makeText(this, R.string.toast_saved, Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
