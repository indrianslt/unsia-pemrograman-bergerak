package com.example.myapplication1;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DashboardActivity extends AppCompatActivity {

    public static final String EXTRA_USERNAME = "USERNAME";
    public static final String EXTRA_USER_ROLE = "USER_ROLE";
    public static final String ROLE_ADMIN = "Admin";
    public static final String ROLE_USER = "User";

    private String username;
    private String userRole;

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
        userRole = ROLE_ADMIN.equals(getIntent().getStringExtra(EXTRA_USER_ROLE))
                ? ROLE_ADMIN : ROLE_USER;

        BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigation);
        bottomNavigation.setOnItemSelectedListener(item -> {
            Fragment fragment;
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_home) {
                fragment = DashboardHomeFragment.newInstance(username, userRole);
            } else if (itemId == R.id.navigation_transactions) {
                fragment = new DashboardTransactionsFragment();
            } else if (itemId == R.id.navigation_history) {
                fragment = new DashboardHistoryFragment();
            } else {
                return false;
            }
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.dashboardFragmentContainer, fragment)
                    .commit();
            return true;
        });

        if (savedInstanceState == null) {
            bottomNavigation.setSelectedItemId(R.id.navigation_home);
        }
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
