package com.example.pemantauancuacatugasakhir;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AdminActivity extends AppCompatActivity {

    private EditText etUpdateCatatan;
    private Button btnKirimCatatan;
    private Button btnTempNormal, btnTempSiaga1, btnTempSiaga2, btnTempSiaga3;
    private TextView tvAdminEmail, tvRiwayatLogin;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        // Inisialisasi UI
        etUpdateCatatan = findViewById(R.id.etUpdateCatatan);
        btnKirimCatatan = findViewById(R.id.btnKirimCatatan);
        tvAdminEmail = findViewById(R.id.tvAdminEmail);
        tvRiwayatLogin = findViewById(R.id.tvRiwayatLogin);

        // Inisialisasi Tombol Template Baru
        btnTempNormal = findViewById(R.id.btnTempNormal);
        btnTempSiaga1 = findViewById(R.id.btnTempSiaga1);
        btnTempSiaga2 = findViewById(R.id.btnTempSiaga2);
        btnTempSiaga3 = findViewById(R.id.btnTempSiaga3);

        // Ambil email dari intent yang dikirim LoginActivity
        String email = getIntent().getStringExtra("EMAIL_ADMIN");
        if (email != null) {
            tvAdminEmail.setText("Email: " + email);
            saveLoginHistory(email);
        }

        // Inisialisasi SharedPreferences
        sharedPreferences = getSharedPreferences("CatatanCuaca", MODE_PRIVATE);

        // Tampilkan riwayat login
        displayLoginHistory();

        // Logika Klik Template dengan teks khusus dari user
        btnTempNormal.setOnClickListener(v -> etUpdateCatatan.setText("Selamat datang para pengunjung. Cuaca saat ini cerah, silakan nikmati waktu Anda di area sungai. Tetap awasi anak-anak dan berhati-hati saat berada di bawah pohon besar. Selamat berlibur!"));
        
        btnTempSiaga1.setOnClickListener(v -> etUpdateCatatan.setText("Mohon perhatian. Angin mulai bertiup kencang. Harap hindari duduk atau berteduh di bawah pohon besar untuk mengantisipasi dahan patah. Tetap waspada dan awasi keluarga Anda."));
        
        btnTempSiaga2.setOnClickListener(v -> etUpdateCatatan.setText("Perhatian! Angin semakin kencang dan berisiko mematahkan dahan pohon. Demi keselamatan, mohon segera naik dari sungai dan menjauh dari area pepohonan sekarang juga. Silakan berpindah ke area terbuka yang lebih aman."));
        
        btnTempSiaga3.setOnClickListener(v -> etUpdateCatatan.setText("PERHATIAN DARURAT! STATUS SIAGA TIGA! Segera tinggalkan area sungai dan pepohonan sekarang juga! Kondisi sangat berbahaya. Tinggalkan barang yang memberatkan dan segera bergerak menuju titik kumpul evakuasi terdekat. Ikuti arahan petugas!"));

        // Tombol Kirim Utama
        btnKirimCatatan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String catatanBaru = etUpdateCatatan.getText().toString();

                if (catatanBaru.isEmpty()) {
                    Toast.makeText(AdminActivity.this, "Catatan tidak boleh kosong", Toast.LENGTH_SHORT).show();
                } else {
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putString("key_catatan", catatanBaru);
                    editor.apply();

                    Toast.makeText(AdminActivity.this, "Catatan Berhasil Diperbarui!", Toast.LENGTH_SHORT).show();
                    etUpdateCatatan.setText(""); 
                }
            }
        });
    }

    private void saveLoginHistory(String email) {
        SharedPreferences historyPrefs = getSharedPreferences("LoginHistory", MODE_PRIVATE);
        String currentHistory = historyPrefs.getString("history_data", "");
        
        String timeStamp = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()).format(new Date());
        String newEntry = "• " + email + " (" + timeStamp + ")\n";
        
        String updatedHistory = newEntry + currentHistory;

        SharedPreferences.Editor editor = historyPrefs.edit();
        editor.putString("history_data", updatedHistory);
        editor.apply();
    }

    private void displayLoginHistory() {
        SharedPreferences historyPrefs = getSharedPreferences("LoginHistory", MODE_PRIVATE);
        String history = historyPrefs.getString("history_data", "Belum ada riwayat login.");
        tvRiwayatLogin.setText(history);
    }
}
