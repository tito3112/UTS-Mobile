package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Deklarasi komponen
    private ImageButton imgbtnPhoto;
    private EditText edtNama, edtAlamat, edtKeluhan;
    private RadioGroup rgJenisKelamin, rgStatusPernikahan, rgStatusPekerjaan;
    private RadioButton rdPria, rdWanita;
    private RadioButton rdMenikah, rdTidakMenikah, rdJandaDuda;
    private RadioButton rdKerja, rdTidakKerja;
    private CheckBox cbMembaca, cbMusic, cbOlahraga;
    private Button btSave, btClear;
    private TextView tDisplay;

    // Data Pasien yang tersimpan
    private String nama, alamat, keluhan, jenisKelamin, statusNikah, statusKerja, hobi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize komponen
        imgbtnPhoto = findViewById(R.id.imgbtn_photo);
        edtNama = findViewById(R.id.edt_1);
        edtAlamat = findViewById(R.id.edt_2);
        edtKeluhan = findViewById(R.id.edit_3);

        // RadioGroup
        rgJenisKelamin = findViewById(R.id.rg_jenis_kelamin);
        rgStatusPernikahan = findViewById(R.id.rg_status_nikah);
        rgStatusPekerjaan = findViewById(R.id.rg_status_kerja);

        // RadioButton
        rdPria = findViewById(R.id.rd_pria);
        rdWanita = findViewById(R.id.rd_wanita);
        rdMenikah = findViewById(R.id.rd_menikah);
        rdTidakMenikah = findViewById(R.id.rd_tidak_menikah);
        rdJandaDuda = findViewById(R.id.rd_janda_duda);
        rdKerja = findViewById(R.id.rd_kerja);
        rdTidakKerja = findViewById(R.id.rd_tidakkerja);

        // CheckBox
        cbMembaca = findViewById(R.id.cb_membaca);
        cbMusic = findViewById(R.id.cb_music);
        cbOlahraga = findViewById(R.id.cb_olahraga);

        // Button
        btSave = findViewById(R.id.bt_save);
        btClear = findViewById(R.id.bt_clear);

        // TextView Display
        tDisplay = findViewById(R.id.t_display);

        // ImageButton Click - Intent ke DetailActivity
        imgbtnPhoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDetailActivity();
            }
        });

        // Button Save Click
        btSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveData();
            }
        });

        // Button Clear Click
        btClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearForm();
            }
        });
    }

    private void saveData() {
        // Ambil data dari EditText
        nama = edtNama.getText().toString().trim();
        alamat = edtAlamat.getText().toString().trim();
        keluhan = edtKeluhan.getText().toString().trim();

        // Ambil Jenis Kelamin
        jenisKelamin = "";
        int selectedJK = rgJenisKelamin.getCheckedRadioButtonId();
        if (selectedJK == R.id.rd_pria) {
            jenisKelamin = "Pria";
        } else if (selectedJK == R.id.rd_wanita) {
            jenisKelamin = "Wanita";
        }

        // Ambil Status Pernikahan
        statusNikah = "";
        int selectedNikah = rgStatusPernikahan.getCheckedRadioButtonId();
        if (selectedNikah == R.id.rd_menikah) {
            statusNikah = "Menikah";
        } else if (selectedNikah == R.id.rd_tidak_menikah) {
            statusNikah = "Tidak Menikah";
        } else if (selectedNikah == R.id.rd_janda_duda) {
            statusNikah = "Janda/Duda";
        }

        // Ambil Status Pekerjaan
        statusKerja = "";
        int selectedKerja = rgStatusPekerjaan.getCheckedRadioButtonId();
        if (selectedKerja == R.id.rd_kerja) {
            statusKerja = "Bekerja";
        } else if (selectedKerja == R.id.rd_tidakkerja) {
            statusKerja = "Tidak Bekerja";
        }

        // Ambil Hobi (CheckBox)
        hobi = "";
        if (cbMembaca.isChecked()) {
            hobi += "Membaca, ";
        }
        if (cbMusic.isChecked()) {
            hobi += "Music, ";
        }
        if (cbOlahraga.isChecked()) {
            hobi += "Olahraga, ";
        }

        // Hapus koma terakhir
        if (!hobi.isEmpty()) {
            hobi = hobi.substring(0, hobi.length() - 2);
        } else {
            hobi = "Tidak ada";
        }

        // Validasi - Semua field harus diisi
        if (nama.isEmpty() || alamat.isEmpty() || jenisKelamin.isEmpty() ||
                statusNikah.isEmpty() || statusKerja.isEmpty()) {
            Toast.makeText(this, "Semua field harus diisi!", Toast.LENGTH_LONG).show();
            return;
        }

        // Format data untuk ditampilkan
        String dataSave = "========== DATA PASIEN ==========\n\n";
        dataSave += "Nama             : " + nama + "\n";
        dataSave += "Alamat           : " + alamat + "\n";
        dataSave += "Jenis Kelamin    : " + jenisKelamin + "\n";
        dataSave += "Status Pernikahan: " + statusNikah + "\n";
        dataSave += "Status Pekerjaan : " + statusKerja + "\n";
        dataSave += "Hobi             : " + hobi + "\n";
        dataSave += "\n=================================\n";
        dataSave += "\nRiwayat Penyakit:\n";
        dataSave += keluhan;

        // Tampilkan di TextView
        tDisplay.setText(dataSave);

        // Toast sukses
        Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show();
    }

    private void openDetailActivity() {
        // Cek apakah data sudah disimpan
        if (nama == null || nama.isEmpty()) {
            Toast.makeText(this, "Silakan Save data terlebih dahulu!", Toast.LENGTH_LONG).show();
            return;
        }

        // Intent Explicit ke DetailActivity
        Intent intent = new Intent(MainActivity.this, DetailActivity.class);

        // Kirim semua data pasien
        intent.putExtra("nama", nama);
        intent.putExtra("alamat", alamat);
        intent.putExtra("jenisKelamin", jenisKelamin);
        intent.putExtra("statusNikah", statusNikah);
        intent.putExtra("statusKerja", statusKerja);
        intent.putExtra("hobi", hobi);
        intent.putExtra("keluhan", keluhan);

        // Start Activity
        startActivity(intent);
    }

    private void clearForm() {
        // Clear EditText
        edtNama.setText("");
        edtAlamat.setText("");
        edtKeluhan.setText("");

        // Clear RadioGroup
        rgJenisKelamin.clearCheck();
        rgStatusPernikahan.clearCheck();
        rgStatusPekerjaan.clearCheck();

        // Clear CheckBox
        cbMembaca.setChecked(false);
        cbMusic.setChecked(false);
        cbOlahraga.setChecked(false);

        // Clear TextView Display
        tDisplay.setText("");

        // Clear data tersimpan
        nama = null;
        alamat = null;
        jenisKelamin = null;
        statusNikah = null;
        statusKerja = null;
        hobi = null;
        keluhan = null;

        // Toast
        Toast.makeText(this, "Form berhasil dikosongkan!", Toast.LENGTH_SHORT).show();
    }
}