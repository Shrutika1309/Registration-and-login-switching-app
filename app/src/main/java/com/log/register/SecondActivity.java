package com.log.register;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    EditText loginUsernameET, loginPasswordET;
    Button btnLogin;
    TextView goToRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        loginUsernameET = findViewById(R.id.loginUsername);
        loginPasswordET = findViewById(R.id.loginPassword);
        btnLogin = findViewById(R.id.btnLogin);
        goToRegister = findViewById(R.id.goToRegister);

        btnLogin.setOnClickListener(v -> {
            String username = loginUsernameET.getText().toString().trim();
            String password = loginPasswordET.getText().toString();

            if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
                Toast.makeText(this, "Please enter username and password", Toast.LENGTH_SHORT).show();
                return;
            }

            // Here you would normally check the credentials
            // For now, we just go to welcome page

            Intent intent = new Intent(this, WelcomeActivity.class);
            intent.putExtra("username", username);
            startActivity(intent);
        });

        goToRegister.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
        });
    }
}
