package com.example.myapplication1;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        EdgeToEdgeHelper.applyInsets(findViewById(R.id.registerRoot), null);

        findViewById(R.id.tvGoLogin).setOnClickListener(v -> finish());
    }
}
