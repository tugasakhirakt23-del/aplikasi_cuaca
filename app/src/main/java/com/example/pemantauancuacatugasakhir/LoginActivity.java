package com.example.pemantauancuacatugasakhir;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin, btnPengunjung;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Inisialisasi ID sesuai XML
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnPengunjung = findViewById(R.id.btnPengunjung);

        // TRIGGER 1: Tombol Pengunjung (Tanpa Cek Password)
        btnPengunjung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });

        // TRIGGER 2: Tombol Login Admin (Cek Email & Password)
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String inputEmail = etEmail.getText().toString();
                String inputPassword = etPassword.getText().toString();

                // Logika Pengecekan
                if (inputEmail.equals("admin@cuaca.com") && inputPassword.equals("admin123")) {
                    // JIKA BENAR
                    Toast.makeText(LoginActivity.this, "Login Admin Berhasil", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(LoginActivity.this, AdminActivity.class);
                    intent.putExtra("EMAIL_ADMIN", inputEmail); // Kirim email ke AdminActivity
                    startActivity(intent);
                    finish();
                } else if (inputEmail.isEmpty() || inputPassword.isEmpty()) {
                    // JIKA KOSONG
                    Toast.makeText(LoginActivity.this, "Email & Password harus diisi!", Toast.LENGTH_SHORT).show();
                } else {
                    // JIKA SALAH
                    Toast.makeText(LoginActivity.this, "Email atau Password Salah!", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}