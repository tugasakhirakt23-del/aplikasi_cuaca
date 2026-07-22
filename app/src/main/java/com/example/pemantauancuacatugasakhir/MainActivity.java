package com.example.pemantauancuacatugasakhir;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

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
                        tvCahayaGateway.setText(cahayaG + " Lux");

                        tvAnginNode1.setText(anginN1 + " m/s");
                        tvCahayaNode1.setText(cahayaN1 + " Lux");

                        tvHujanNode2.setText(hujanN2);
                        tvSuhuNode2.setText(suhuN2 + "°C");
                        tvLembabNode2.setText(lembabN2 + "%");

                        // Ambil Catatan Admin dari Firebase (jika ada)
                        String catatan = dataSnapshot.child("catatan_admin").getValue() != null ? dataSnapshot.child("catatan_admin").getValue().toString() : "Belum ada catatan.";
                        etCatatan.setText(catatan);

                        // Logika Status Gabungan
                        double valHujan = Double.parseDouble(hujanN2);
                        if (valHujan < 300) {
                            tvStatusGabungan.setText("🚨 Bahaya Hujan Deras!");
                            tvStatusGabungan.setTextColor(Color.RED);
                        } else if (valHujan < 700) {
                            tvStatusGabungan.setText("⚠️ Waspada Mendung");
                            tvStatusGabungan.setTextColor(Color.parseColor("#FFA500"));
                        } else {
                            tvStatusGabungan.setText("☀️ Cuaca Cerah / Normal");
                            tvStatusGabungan.setTextColor(Color.parseColor("#00A859"));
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