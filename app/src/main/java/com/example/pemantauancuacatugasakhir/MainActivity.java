package com.example.pemantauancuacatugasakhir;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class MainActivity extends AppCompatActivity {

    // GATEWAY
    private TextView tvSuhuGateway, tvLembabGateway, tvCahayaGateway;
    // NODE 1
    private TextView tvAnginNode1, tvCahayaNode1;
    // NODE 2
    private TextView tvHujanNode2, tvSuhuNode2, tvLembabNode2;
    // STATUS GABUNGAN
    private TextView tvStatusGabungan;

    private EditText etCatatan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Inisialisasi ID sesuai XML
        tvSuhuGateway = findViewById(R.id.tvSuhuGateway);
        tvLembabGateway = findViewById(R.id.tvLembabGateway);
        tvCahayaGateway = findViewById(R.id.tvCahayaGateway);

        tvAnginNode1 = findViewById(R.id.tvAnginNode1);
        tvCahayaNode1 = findViewById(R.id.tvCahayaNode1);

        tvHujanNode2 = findViewById(R.id.tvHujanNode2);
        tvSuhuNode2 = findViewById(R.id.tvSuhuNode2);
        tvLembabNode2 = findViewById(R.id.tvLembabNode2);

        tvStatusGabungan = findViewById(R.id.tvStatusGabungan);
        etCatatan = findViewById(R.id.etCatatan);

        // Firebase Setup - Menggunakan URL spesifik Realtime Database
        FirebaseDatabase database = FirebaseDatabase.getInstance("https://tugasakhir-d551b-default-rtdb.firebaseio.com");
        DatabaseReference myRef = database.getReference("data_cuaca");

        myRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    try {
                        // GATEWAY DATA
                        String suhuG = dataSnapshot.child("gateway").child("suhu").getValue() != null ? dataSnapshot.child("gateway").child("suhu").getValue().toString() : "0";
                        String lembabG = dataSnapshot.child("gateway").child("kelembapan").getValue() != null ? dataSnapshot.child("gateway").child("kelembapan").getValue().toString() : "0";
                        String cahayaG = dataSnapshot.child("gateway").child("cahaya").getValue() != null ? dataSnapshot.child("gateway").child("cahaya").getValue().toString() : "0";

                        // NODE 1 DATA
                        String anginN1 = dataSnapshot.child("node_1").child("kecepatan_angin").getValue() != null ? dataSnapshot.child("node_1").child("kecepatan_angin").getValue().toString() : "0";
                        String cahayaN1 = dataSnapshot.child("node_1").child("cahaya").getValue() != null ? dataSnapshot.child("node_1").child("cahaya").getValue().toString() : "0";

                        // NODE 2 DATA
                        String hujanN2 = dataSnapshot.child("node_2").child("hujan").getValue() != null ? dataSnapshot.child("node_2").child("hujan").getValue().toString() : "0";
                        if (hujanN2.equals("0") && dataSnapshot.child("node2").exists()) {
                            hujanN2 = dataSnapshot.child("node2").child("hujan").getValue() != null ? dataSnapshot.child("node2").child("hujan").getValue().toString() : "0";
                        }

                        DataSnapshot node2Snap = dataSnapshot.child("node_2").exists() ? dataSnapshot.child("node_2") : dataSnapshot.child("node2");
                        String suhuN2 = node2Snap.child("suhu").getValue() != null ? node2Snap.child("suhu").getValue().toString() : "0";
                        String lembabN2 = node2Snap.child("kelembapan").getValue() != null ? node2Snap.child("kelembapan").getValue().toString() : "0";

                        // Update UI TextView
                        tvSuhuGateway.setText(suhuG + "°C");
                        tvLembabGateway.setText(lembabG + "%");
                        tvCahayaGateway.setText(cahayaG + " ADC");

                        tvAnginNode1.setText(anginN1 + " m/s");
                        tvCahayaNode1.setText(cahayaN1 + " ADC");

                        tvHujanNode2.setText(hujanN2 + " ADC");
                        tvSuhuNode2.setText(suhuN2 + "°C");
                        tvLembabNode2.setText(lembabN2 + "%");

                        // --- BAGIAN CATATAN PENGUNJUNG ---
                        // Mengambil catatan terakhir yang dikirim admin dari node "catatan_admin"
                        String catatanFirebase = dataSnapshot.child("catatan_admin").getValue() != null ? 
                                                dataSnapshot.child("catatan_admin").getValue().toString() : 
                                                "Belum ada catatan dari pengelola.";
                        
                        // Menampilkan ke EditText (Khusus Pengunjung)
                        etCatatan.setText(catatanFirebase);

                        // Logika Status Gabungan (Fokus Angin & Malam)
                        double valHujan = Double.parseDouble(hujanN2);
                        double valCahayaG = Double.parseDouble(cahayaG);
                        double valAngin = Double.parseDouble(anginN1);

                        // Ambil waktu saat ini
                        Calendar now = Calendar.getInstance();
                        int hour = now.get(Calendar.HOUR_OF_DAY);
                        int minute = now.get(Calendar.MINUTE);
                        double currentTime = hour + (minute / 60.0);

                        // Rentang waktu malam: 20:00 (20.0) s/d 04:30 (4.5)
                        boolean isNightTime = (currentTime >= 20.0 || currentTime <= 4.5);

                        // PRIORITAS STATUS (Berdasarkan kombinasi Sensor)
                        if (valAngin >= 13.1) {
                            tvStatusGabungan.setText("🌪️ Angin Kencang (Bahaya)");
                            tvStatusGabungan.setTextColor(Color.RED);
                        } else if (valHujan < 500) {
                            tvStatusGabungan.setText("🌧️ Hujan Deras");
                            tvStatusGabungan.setTextColor(Color.parseColor("#1976D2")); // Biru
                        } else if (isNightTime) {
                            tvStatusGabungan.setText("🌙 Malam Hari");
                            tvStatusGabungan.setTextColor(Color.BLUE);
                        } else if (valHujan < 800) {
                            tvStatusGabungan.setText("🌦️ Gerimis / Mendung");
                            tvStatusGabungan.setTextColor(Color.GRAY);
                        } else if (valAngin >= 5.0) {
                            tvStatusGabungan.setText("🌬️ Berangin");
                            tvStatusGabungan.setTextColor(Color.parseColor("#0097A7"));
                        } else if (valCahayaG < 1000) {
                            tvStatusGabungan.setText("☀️ Cerah Terik");
                            tvStatusGabungan.setTextColor(Color.parseColor("#FBC02D")); // Kuning
                        } else if (valCahayaG < 3000) {
                            tvStatusGabungan.setText("🌤️ Cerah Berawan");
                            tvStatusGabungan.setTextColor(Color.parseColor("#2E7D32")); // Hijau
                        } else {
                            tvStatusGabungan.setText("☁️ Berawan");
                            tvStatusGabungan.setTextColor(Color.GRAY);
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(MainActivity.this, "Firebase Error: " + error.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
