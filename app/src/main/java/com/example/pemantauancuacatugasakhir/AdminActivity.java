package com.example.pemantauancuacatugasakhir;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

// Pastikan namanya AdminActivity (Sesuai nama file)
public class AdminActivity extends AppCompatActivity {

    private EditText etUpdateCatatan;
    private Button btnKirimCatatan;
    private DatabaseReference databaseRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Pastikan layoutnya activity_admin
        setContentView(R.layout.activity_admin);

        etUpdateCatatan = findViewById(R.id.etUpdateCatatan);
        btnKirimCatatan = findViewById(R.id.btnKirimCatatan);

        // Firebase Setup - Tanpa URL agar otomatis
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        databaseRef = database.getReference("data_cuaca");

        btnKirimCatatan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String catatanBaru = etUpdateCatatan.getText().toString();

                if (catatanBaru.isEmpty()) {
                    Toast.makeText(AdminActivity.this, "Catatan tidak boleh kosong", Toast.LENGTH_SHORT).show();
                } else {
                    // Simpan ke Firebase agar bisa dibaca MainActivity di HP manapun
                    databaseRef.child("catatan_admin").setValue(catatanBaru);

                    Toast.makeText(AdminActivity.this, "Catatan Berhasil Dikirim ke Firebase!", Toast.LENGTH_SHORT).show();
                    etUpdateCatatan.setText(""); // Kosongkan kolom setelah kirim
                }
            }
        });

        // Contoh Template Tombol (Opsional: Tambahkan listener jika ingin berfungsi)
        findViewById(R.id.btnTempNormal).setOnClickListener(v -> etUpdateCatatan.setText("Cuaca saat ini terpantau Normal. Tetap waspada."));
        findViewById(R.id.btnTempSiaga1).setOnClickListener(v -> etUpdateCatatan.setText("Siaga 1: Potensi mendung tebal, siapkan payung."));
        findViewById(R.id.btnTempSiaga2).setOnClickListener(v -> etUpdateCatatan.setText("Siaga 2: Hujan mulai turun di beberapa titik."));
        findViewById(R.id.btnTempSiaga3).setOnClickListener(v -> etUpdateCatatan.setText("Siaga 3: Hujan deras dan angin kencang!"));
    }
}