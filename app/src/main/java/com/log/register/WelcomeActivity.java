package com.log.register;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    TextView helloText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        helloText = findViewById(R.id.helloText);

        String username = getIntent().getStringExtra("username");
        if (username != null && !username.isEmpty()) {
            helloText.setText("Hello, " + username + "!");
        } else {
            helloText.setText("Hello!");
        }
    }
}
