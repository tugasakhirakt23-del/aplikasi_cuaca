package com.example.pemantauancuacatugasakhir;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

// Pastikan namanya AdminActivity (Sesuai nama file)
public class AdminActivity extends AppCompatActivity {

    private EditText etUpdateCatatan;
    private Button btnKirimCatatan;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Pastikan layoutnya activity_admin
        setContentView(R.layout.activity_admin);

        etUpdateCatatan = findViewById(R.id.etUpdateCatatan);
        btnKirimCatatan = findViewById(R.id.btnKirimCatatan);

        // Inisialisasi SharedPreferences (Nama harus sama dengan di MainActivity)
        sharedPreferences = getSharedPreferences("CatatanCuaca", MODE_PRIVATE);

        btnKirimCatatan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String catatanBaru = etUpdateCatatan.getText().toString();

                if (catatanBaru.isEmpty()) {
                    Toast.makeText(AdminActivity.this, "Catatan tidak boleh kosong", Toast.LENGTH_SHORT).show();
                } else {
                    // Simpan ke memori agar bisa dibaca MainActivity
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putString("key_catatan", catatanBaru);
                    editor.apply();

                    Toast.makeText(AdminActivity.this, "Catatan Pengunjung Berhasil Diperbarui!", Toast.LENGTH_SHORT).show();
                    etUpdateCatatan.setText(""); // Kosongkan kolom setelah kirim
                }
            }
        });
    }
}