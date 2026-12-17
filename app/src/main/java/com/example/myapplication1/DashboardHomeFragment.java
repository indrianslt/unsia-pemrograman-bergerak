package com.example.myapplication1;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DashboardHomeFragment extends Fragment {

    private static final String ARG_USERNAME = "username";
    private static final String ARG_USER_ROLE = "user_role";

    private TextView tvTotalBalance;
    private TextView tvTotalIncome;
    private TextView tvTotalExpense;

    public static DashboardHomeFragment newInstance(String username, String userRole) {
        DashboardHomeFragment fragment = new DashboardHomeFragment();
        Bundle args = new Bundle();
        args.putString(ARG_USERNAME, username);
        args.putString(ARG_USER_ROLE, userRole);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard_home, container, false);
        Bundle args = getArguments();
        String username = args == null ? getString(R.string.default_username)
                : args.getString(ARG_USERNAME, getString(R.string.default_username));
        String userRole = args == null ? DashboardActivity.ROLE_USER
                : args.getString(ARG_USER_ROLE, DashboardActivity.ROLE_USER);

        ((TextView) view.findViewById(R.id.tvGreeting))
                .setText(getString(R.string.greeting_format, username));
        ((TextView) view.findViewById(R.id.tvUserRole))
                .setText(getString(R.string.status_format, userRole));

        tvTotalBalance = view.findViewById(R.id.tvTotalBalance);
        tvTotalIncome = view.findViewById(R.id.tvTotalIncome);
        tvTotalExpense = view.findViewById(R.id.tvTotalExpense);

        View reportButton = view.findViewById(R.id.btnOpenReport);
        boolean isAdmin = DashboardActivity.ROLE_ADMIN.equals(userRole);
        reportButton.setVisibility(isAdmin ? View.VISIBLE : View.GONE);
        reportButton.setOnClickListener(v ->
                startActivity(new Intent(requireContext(), ReportActivity.class)));

        refreshSummary();
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshSummary();
    }

    private void refreshSummary() {
        if (tvTotalBalance == null) {
            return;
        }
        TransactionRepository repo = TransactionRepository.getInstance();
        tvTotalBalance.setText(MoneyFormat.rupiah(repo.getBalance()));
        tvTotalIncome.setText(MoneyFormat.rupiah(repo.getTotalIncome()));
        tvTotalExpense.setText(MoneyFormat.rupiah(repo.getTotalExpense()));
    }
}
