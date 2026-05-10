package com.example.bookingfutsal;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class ResultActivity extends AppCompatActivity {

    TextView tvHasil;
    Button btnCall, btnMaps;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvHasil = findViewById(R.id.tvHasil);
        btnCall = findViewById(R.id.btnCall);
        btnMaps = findViewById(R.id.btnMaps);

        String nama =
                getIntent().getStringExtra("nama");

        String hp =
                getIntent().getStringExtra("hp");

        String lapangan =
                getIntent().getStringExtra("lapangan");

        String jam =
                getIntent().getStringExtra("jam");

        String durasi =
                getIntent().getStringExtra("durasi");

        String fasilitas =
                getIntent().getStringExtra("fasilitas");

        String waktuMain =
                getIntent().getStringExtra("waktuMain");

        int hargaAsli =
                getIntent().getIntExtra(
                        "hargaAsli",
                        0
                );

        int diskon =
                getIntent().getIntExtra(
                        "diskon",
                        0
                );

        int totalHarga =
                getIntent().getIntExtra(
                        "totalHarga",
                        0
                );

        String hasil =
                "👤 Nama : " + nama +
                        "\n\n📞 No HP : " + hp +
                        "\n\n⚽ Lapangan : " + lapangan +
                        "\n\n🕒 Waktu Main : " + waktuMain +
                        "\n\n⏳ Durasi : " + durasi +
                        "\n\n🥤 Fasilitas : " + fasilitas +
                        "\n\n💸 Harga Asli : Rp" + hargaAsli +
                        "\n\n🔥 Diskon Promo 10% : Rp" + diskon +
                        "\n\n💰 Total Bayar : Rp" + totalHarga;

        tvHasil.setText(hasil);

        // BUTTON CALL ADMIN

        btnCall.setOnClickListener(v -> {

            Intent intent =
                    new Intent(Intent.ACTION_DIAL);

            intent.setData(
                    Uri.parse("tel:08123456789")
            );

            startActivity(intent);

        });

        // BUTTON MAPS

        btnMaps.setOnClickListener(v -> {

            Uri uri = Uri.parse(
                    "https://maps.google.com/?q=EBI+FUTSAL"
            );

            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    uri
            );

            startActivity(intent);

        });
    }
}