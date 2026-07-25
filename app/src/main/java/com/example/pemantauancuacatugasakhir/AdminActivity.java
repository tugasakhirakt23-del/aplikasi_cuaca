package com.example.pemantauancuacatugasakhir;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AdminActivity extends AppCompatActivity {

    private EditText etUpdateCatatan;
    private Button btnKirimCatatan;
    private Button btnTempNormal, btnTempSiaga1, btnTempSiaga2, btnTempSiaga3;
    private TextView tvAdminEmail, tvRiwayatLogin;
    private DatabaseReference databaseRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        // 1. Inisialisasi UI
        etUpdateCatatan = findViewById(R.id.etUpdateCatatan);
        btnKirimCatatan = findViewById(R.id.btnKirimCatatan);
        tvAdminEmail = findViewById(R.id.tvAdminEmail);
        tvRiwayatLogin = findViewById(R.id.tvRiwayatLogin);

        // Inisialisasi Tombol Template
        btnTempNormal = findViewById(R.id.btnTempNormal);
        btnTempSiaga1 = findViewById(R.id.btnTempSiaga1);
        btnTempSiaga2 = findViewById(R.id.btnTempSiaga2);
        btnTempSiaga3 = findViewById(R.id.btnTempSiaga3);

        // 2. Firebase Setup (Gunakan URL yang sama dengan MainActivity)
        FirebaseDatabase database = FirebaseDatabase.getInstance("https://tugasakhir-d551b-default-rtdb.firebaseio.com");
        databaseRef = database.getReference("data_cuaca");

        // 3. Ambil email dari intent yang dikirim LoginActivity
        String email = getIntent().getStringExtra("EMAIL_ADMIN");
        if (email != null) {
            tvAdminEmail.setText("Email: " + email);
            saveLoginHistory(email);
        }

        // Tampilkan riwayat login dari SharedPreferences
        displayLoginHistory();

        // 4. Logika Klik Template (Auto-fill ke EditText)
        btnTempNormal.setOnClickListener(v -> etUpdateCatatan.setText("Selamat datang para pengunjung. Cuaca saat ini cerah, silakan nikmati waktu Anda di area sungai. Tetap awasi anak-anak dan berhati-hati saat berada di bawah pohon besar. Selamat berlibur!"));
        
        btnTempSiaga1.setOnClickListener(v -> etUpdateCatatan.setText("Mohon perhatian. Angin mulai bertiup kencang. Harap hindari duduk atau berteduh di bawah pohon besar untuk mengantisipasi dahan patah. Tetap waspada dan awasi keluarga Anda."));
        
        btnTempSiaga2.setOnClickListener(v -> etUpdateCatatan.setText("Perhatian! Angin semakin kencang dan berisiko mematahkan dahan pohon. Demi keselamatan, mohon segera naik dari sungai dan menjauh dari area pepohonan sekarang juga. Silakan berpindah ke area terbuka yang lebih aman."));
        
        btnTempSiaga3.setOnClickListener(v -> etUpdateCatatan.setText("PERHATIAN DARURAT! STATUS SIAGA TIGA! Segera tinggalkan area sungai dan pepohonan sekarang juga! Kondisi sangat berbahaya. Tinggalkan barang yang memberatkan dan segera bergerak menuju titik kumpul evakuasi terdekat. Ikuti arahan petugas!"));

        // 5. Tombol Kirim Utama (Kirim ke Firebase)
        btnKirimCatatan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String catatanBaru = etUpdateCatatan.getText().toString();

                if (catatanBaru.isEmpty()) {
                    Toast.makeText(AdminActivity.this, "Catatan tidak boleh kosong", Toast.LENGTH_SHORT).show();
                } else {
                    // SEKARANG KIRIM KE FIREBASE (Agar MainActivity bisa baca)
                    databaseRef.child("catatan_admin").setValue(catatanBaru)
                        .addOnSuccessListener(aVoid -> {
                            Toast.makeText(AdminActivity.this, "Catatan Berhasil Terupdate di Firebase!", Toast.LENGTH_SHORT).show();
                            etUpdateCatatan.setText(""); 
                        })
                        .addOnFailureListener(e -> {
                            Toast.makeText(AdminActivity.this, "Gagal kirim: " + e.getMessage(), Toast.LENGTH_LONG).show();
                        });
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
