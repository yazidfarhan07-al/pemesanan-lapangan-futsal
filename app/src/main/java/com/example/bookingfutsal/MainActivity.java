package com.example.bookingfutsal;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etNama, etHp;
    Spinner spinnerLapangan, spinnerJam, spinnerDurasi;
    CheckBox cbMinum;
    Button btnSubmit;
    ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNama = findViewById(R.id.etNama);
        etHp = findViewById(R.id.etHp);
        spinnerLapangan = findViewById(R.id.spinnerLapangan);
        spinnerJam = findViewById(R.id.spinnerJam);
        spinnerDurasi = findViewById(R.id.spinnerDurasi);
        cbMinum = findViewById(R.id.cbMinum);
        btnSubmit = findViewById(R.id.btnSubmit);
        imageView = findViewById(R.id.imageView);

        String[] lapangan = {
                "Pilih Lapangan",
                "Lapangan A",
                "Lapangan B",
                "Lapangan C"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                lapangan
        );

        spinnerLapangan.setAdapter(adapter);

        String[] jam = {
                "Pilih Jam",
                "09:00",
                "10:00",
                "11:00",
                "12:00",
                "13:00",
                "14:00",
                "15:00",
                "16:00",
                "17:00",
                "18:00",
                "19:00",
                "20:00",
                "21:00",
                "22:00",
                "23:00"
        };

        ArrayAdapter<String> jamAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                jam
        );

        spinnerJam.setAdapter(jamAdapter);

        String[] durasi = {
                "Pilih Durasi",
                "1 Jam",
                "2 Jam",
                "3 Jam",
                "4 Jam",
                "5 Jam"
        };

        ArrayAdapter<String> durasiAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                durasi
        );

        spinnerDurasi.setAdapter(durasiAdapter);

        SharedPreferences sp =
                getSharedPreferences("DATA", MODE_PRIVATE);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nama =
                        etNama.getText().toString().trim();

                String hp =
                        etHp.getText().toString().trim();

                String lapangan =
                        spinnerLapangan.getSelectedItem().toString();

                String jam =
                        spinnerJam.getSelectedItem().toString();

                String durasi =
                        spinnerDurasi.getSelectedItem().toString();

                if (nama.isEmpty() &&
                        hp.isEmpty() &&
                        lapangan.equals("Pilih Lapangan") &&
                        jam.equals("Pilih Jam") &&
                        durasi.equals("Pilih Durasi")) {

                    Toast.makeText(
                            MainActivity.this,
                            "Semua field harus di isi",
                            Toast.LENGTH_SHORT
                    ).show();

                    return;
                }

                if (nama.isEmpty()) {
                    etNama.setError("Nama wajib diisi");
                    return;
                }

                if (hp.isEmpty()) {
                    etHp.setError("No HP wajib diisi");
                    return;
                }

                if (lapangan.equals("Pilih Lapangan")) {
                    Toast.makeText(
                            MainActivity.this,
                            "Pilih lapangan dulu",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }

                if (jam.equals("Pilih Jam")) {
                    Toast.makeText(
                            MainActivity.this,
                            "Pilih jam dulu",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }

                if (durasi.equals("Pilih Durasi")) {
                    Toast.makeText(
                            MainActivity.this,
                            "Pilih durasi dulu",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }

                String fasilitas = "";

                if (cbMinum.isChecked()) {
                    fasilitas = "Free Minum";
                }

                if (fasilitas.isEmpty()) {
                    Toast.makeText(
                            MainActivity.this,
                            "Pilih fasilitas dulu",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }

                // CEK JADWAL BENTROK

                if (lapangan.equals("Lapangan A") &&
                        (jam.equals("13:00") ||
                                jam.equals("14:00"))) {

                    Toast.makeText(
                            MainActivity.this,
                            "Lapangan A sudah terboking",
                            Toast.LENGTH_SHORT
                    ).show();

                    return;
                }

                if (lapangan.equals("Lapangan B") &&
                        (jam.equals("15:00") ||
                                jam.equals("16:00"))) {

                    Toast.makeText(
                            MainActivity.this,
                            "Lapangan B sudah terboking",
                            Toast.LENGTH_SHORT
                    ).show();

                    return;
                }

                if (lapangan.equals("Lapangan C")) {

                    Toast.makeText(
                            MainActivity.this,
                            "Lapangan C sudah full",
                            Toast.LENGTH_SHORT
                    ).show();

                    return;
                }

                int hargaPerJam = 150000;

                int totalJam = Integer.parseInt(
                        durasi.replace(" Jam", "")
                );

                int hargaAsli = hargaPerJam * totalJam;

                int diskon = hargaAsli * 10 / 100;

                int totalHarga = hargaAsli - diskon;

                String[] pisahJam = jam.split(":");

                int jamAwal = Integer.parseInt(pisahJam[0]);

                String menit = pisahJam[1];

                int jamAkhir = jamAwal + totalJam;

                String waktuMain =
                        jam + " - " + jamAkhir + ":" + menit;

                SharedPreferences.Editor editor = sp.edit();

                editor.putString("nama", nama);

                editor.apply();

                Intent intent = new Intent(
                        MainActivity.this,
                        ResultActivity.class
                );

                intent.putExtra("nama", nama);
                intent.putExtra("hp", hp);
                intent.putExtra("lapangan", lapangan);
                intent.putExtra("jam", jam);
                intent.putExtra("durasi", durasi);
                intent.putExtra("fasilitas", fasilitas);
                intent.putExtra("hargaAsli", hargaAsli);
                intent.putExtra("diskon", diskon);
                intent.putExtra("totalHarga", totalHarga);
                intent.putExtra("waktuMain", waktuMain);

                startActivity(intent);
            }
        });
    }
}