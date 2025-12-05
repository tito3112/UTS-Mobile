package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    //private ImageView imgPhoto;
    private TextView txtNama, txtAlamat, txtJenisKelamin, txtStatusNikah;
    private TextView txtStatusKerja, txtHobi, txtRiwayat;
    private Button btnKembali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Initialize components
        imgPhoto = findViewById(R.id.img_photo_detail);
        txtNama = findViewById(R.id.txt_nama_detail);
        txtAlamat = findViewById(R.id.txt_alamat_detail);
        txtJenisKelamin = findViewById(R.id.txt_jk_detail);
        txtStatusNikah = findViewById(R.id.txt_status_nikah_detail);
        txtStatusKerja = findViewById(R.id.txt_status_kerja_detail);
        txtHobi = findViewById(R.id.txt_hobi_detail);
        txtRiwayat = findViewById(R.id.txt_riwayat_detail);
        btnKembali = findViewById(R.id.btn_kembali);

        // Ambil data dari Intent
        String nama = getIntent().getStringExtra("nama");
        String alamat = getIntent().getStringExtra("alamat");
        String jenisKelamin = getIntent().getStringExtra("jenisKelamin");
        String statusNikah = getIntent().getStringExtra("statusNikah");
        String statusKerja = getIntent().getStringExtra("statusKerja");
        String hobi = getIntent().getStringExtra("hobi");
        String keluhan = getIntent().getStringExtra("keluhan");

        // Tampilkan data
        txtNama.setText("Nama: " + nama);
        txtAlamat.setText("Alamat: " + alamat);
        txtJenisKelamin.setText("Jenis Kelamin: " + jenisKelamin);
        txtStatusNikah.setText("Status Pernikahan: " + statusNikah);
        txtStatusKerja.setText("Status Pekerjaan: " + statusKerja);
        txtHobi.setText("Hobi: " + hobi);
        txtRiwayat.setText("Riwayat Penyakit: " + keluhan);

        // Button Kembali
        btnKembali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Kembali ke MainActivity
            }
        });
    }
}