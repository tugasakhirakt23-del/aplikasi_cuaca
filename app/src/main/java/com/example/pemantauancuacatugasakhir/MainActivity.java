package com.example.pemantauancuacatugasakhir;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Deklarasi variabel untuk komponen UI cuaca
    private TextView tvSuhu, tvKelembaban, tvAngin, tvCahaya, tvHujan;

    // Deklarasi variabel untuk fitur catatan
    private EditText etCatatan;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Inisialisasi ID komponen cuaca sesuai di XML
        tvSuhu = findViewById(R.id.tvSuhu);
        tvKelembaban = findViewById(R.id.tvKelembaban);
        tvAngin = findViewById(R.id.tvAngin);
        tvCahaya = findViewById(R.id.tvCahaya);
        tvHujan = findViewById(R.id.tvHujan);

        // 2. Inisialisasi ID komponen catatan
        etCatatan = findViewById(R.id.etCatatan);

        // 3. Inisialisasi SharedPreferences (Nama "CatatanCuaca" harus sama dengan di AdminActivity)
        sharedPreferences = getSharedPreferences("CatatanCuaca", MODE_PRIVATE);

        // Contoh data cuaca awal (Nantinya bisa diupdate otomatis dari sensor)
        updateDataCuaca("28", "80", "5.2", "450", "Cerah Berawan");

        // Memanggil data catatan saat pertama kali dibuka
        tampilkanCatatanTerbaru();
    }

    // Fungsi ini berjalan setiap kali Pengunjung membuka/kembali ke halaman ini
    @Override
    protected void onResume() {
        super.onResume();
        tampilkanCatatanTerbaru();
    }

    // Fungsi untuk mengambil data catatan yang dikirim oleh Admin
    private void tampilkanCatatanTerbaru() {
        if (sharedPreferences != null) {
            String catatanDariAdmin = sharedPreferences.getString("key_catatan", "Belum ada catatan dari admin.");
            etCatatan.setText(catatanDariAdmin);
        }
    }

    // Fungsi untuk memperbarui tampilan teks data cuaca
    private void updateDataCuaca(String suhu, String lembab, String angin, String cahaya, String hujan) {
        tvSuhu.setText(suhu + "°C");
        tvKelembaban.setText(lembab + "%");
        tvAngin.setText(angin + " m/s");
        tvCahaya.setText(cahaya + " Lux");
        tvHujan.setText(hujan);
    }
}