package com.example.citytales.activities;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.citytales.R;
import com.example.citytales.network.ApiClient;
import com.example.citytales.network.ApiResponse;
import com.example.citytales.network.ApiService;
import com.example.citytales.preferences.TokenManager;
import com.example.citytales.models.User;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;

    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        apiService = ApiClient.getApiService();

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);

// java
        Button btnGoRegister = findViewById(R.id.btnGoRegister);
        btnGoRegister.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class))
        );


        btnLogin.setOnClickListener(v -> doLogin());
    }

    private void doLogin() {
        String email = etEmail.getText().toString().trim();
        String pwd = etPassword.getText().toString().trim();
        if (email.isEmpty() || pwd.isEmpty()) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        User creds = new User();
        creds.setEmail(email);
        creds.setPassword(pwd);

        apiService.login(creds).enqueue(new Callback<ApiResponse<Object>>() {
            @Override
            public void onResponse(Call<ApiResponse<Object>> call, Response<ApiResponse<Object>> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(LoginActivity.this, "Login failed", Toast.LENGTH_SHORT).show();
                    return;
                }

                // CLEAR OLD TOKEN (important)
                TokenManager.clearToken(LoginActivity.this);

                // Backend returns token in response.data or similar — adapt as your backend returns
                // Example: response.body().getData() might be a Map with token field.
                // Here we try to extract token if data is a Map<String, Object>.
                Object data = response.body().getData();
                String token = null;
                try {
                    // if backend returns {"data": {"token": "ey..."}}
                    java.util.Map<?,?> map = (java.util.Map<?,?>) data;
                    if (map.get("token") != null) token = map.get("token").toString();
                } catch (Exception e) {
                    // fallback: if data is String token
                    if (data instanceof String) token = (String) data;
                }

                if (token != null) {
                    TokenManager.saveToken(LoginActivity.this, token);
                    Toast.makeText(LoginActivity.this, "Logged in", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(LoginActivity.this, com.example.citytales.activities.MapActivity.class));
                    finish();
                } else {
                    Toast.makeText(LoginActivity.this, "Login succeeded but token not found", Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<Object>> call, Throwable t) {
                Toast.makeText(LoginActivity.this, "Network error: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
