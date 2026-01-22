package com.example.lksemployeeapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.lksemployeeapp.Handler.HttpRequest;
import com.example.lksemployeeapp.Handler.HttpResponse;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.concurrent.ExecutionException;

public class LoginActivity extends AppCompatActivity {

    Button btnLogin;
    EditText edUsername;
    EditText edPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        btnLogin = findViewById(R.id.btnLogin);
        edUsername = findViewById(R.id.edUsername);
        edPassword = findViewById(R.id.edPassword2);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (edUsername.getText().toString().isEmpty() || edPassword.getText().toString().isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Username dan Password wajib diisi", Toast.LENGTH_SHORT).show();
                }

                HttpRequest request = new HttpRequest("/login", "POST");

                try {
                    HttpResponse response = request.execute(new JSONObject()
                            .put("U_NAME", edUsername.getText().toString())
                            .put("U_PASSWORD", edPassword.getText().toString())
                            .toString()).get();

                    JSONObject data = new JSONObject(response.getResponseData());

                    if (response.getCode() != 200) {
                        Toast.makeText(LoginActivity.this, data.getString("message"), Toast.LENGTH_SHORT).show();
                    } else if (response.getCode() == 200) {
                        startActivity(new Intent(LoginActivity.this, MainActivity.class));
                    }

                } catch (ExecutionException e) {
                    throw new RuntimeException(e);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }
}