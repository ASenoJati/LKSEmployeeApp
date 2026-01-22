package com.example.lksemployeeapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lksemployeeapp.Handler.HttpRequest;
import com.example.lksemployeeapp.Handler.HttpResponse;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.concurrent.ExecutionException;

public class RegisterActivity extends AppCompatActivity {

    Button btnRegister;
    EditText edName;
    EditText edEmail;
    EditText edAge;
    EditText edPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        btnRegister = findViewById(R.id.btnLogin);
        edName = findViewById(R.id.edUsername);
        edEmail = findViewById(R.id.edPassword2);
        edAge = findViewById(R.id.edAge);
        edPassword = findViewById(R.id.edPassword);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (edName.getText().toString().isEmpty() || edEmail.getText().toString().isEmpty() || edAge.getText().toString().isEmpty() || edPassword.getText().toString().isEmpty()) {
                    Toast.makeText(RegisterActivity.this, "Semua wajib diisi", Toast.LENGTH_SHORT).show();
                }

                HttpRequest request = new HttpRequest("/register", "POST");

                try {
                    HttpResponse response = request.execute(new JSONObject()
                            .put("username", edEmail.getText().toString())
                            .put("password", edPassword.getText().toString())
                            .toString()).get();

                    if (response.getCode() != 200) {
                        Toast.makeText(RegisterActivity.this, "Register Gagal", Toast.LENGTH_SHORT).show();
                    } else if (response.getCode() == 200) {
                        startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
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