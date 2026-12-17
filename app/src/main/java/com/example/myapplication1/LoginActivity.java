package com.example.myapplication1;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;

public class LoginActivity extends AppCompatActivity {

    private static final long SPLASH_DURATION_MS = 3000;

    private boolean keepSplash = true;

    private EditText etUsername;
    private EditText etPassword;
    private Spinner spinnerStatus;
    private UserStore userStore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);
        splashScreen.setKeepOnScreenCondition(() -> keepSplash);
        new Handler(Looper.getMainLooper()).postDelayed(() -> keepSplash = false,
                SPLASH_DURATION_MS);

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        EdgeToEdgeHelper.applyInsets(findViewById(R.id.loginRoot), null);

        userStore = new UserStore(this);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        spinnerStatus = findViewById(R.id.spinnerStatus);
        Button btnLogin = findViewById(R.id.btnLogin);
        btnLogin.setOnClickListener(v -> attemptLogin());

        findViewById(R.id.tvGoRegister).setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void attemptLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString();

        if (TextUtils.isEmpty(username)) {
            etUsername.setError(getString(R.string.error_username_empty));
            return;
        }
        if (TextUtils.isEmpty(password)) {
            etPassword.setError(getString(R.string.error_password_empty));
            return;
        }
        String role = spinnerStatus.getSelectedItemPosition() == 0
                ? DashboardActivity.ROLE_ADMIN
                : DashboardActivity.ROLE_USER;
        boolean validCredentials;
        if (DashboardActivity.ROLE_ADMIN.equals(role)) {
            validCredentials = "admin".equals(username) && "admin123".equals(password);
        } else {
            validCredentials = ("user".equals(username) && "user123".equals(password))
                    || userStore.checkLogin(username, password);
        }
        if (!validCredentials) {
            Toast.makeText(this, R.string.error_login_failed, Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(this, DashboardActivity.class);
        intent.putExtra(DashboardActivity.EXTRA_USERNAME, username);
        intent.putExtra(DashboardActivity.EXTRA_USER_ROLE, role);
        startActivity(intent);
        finish();
    }
}
