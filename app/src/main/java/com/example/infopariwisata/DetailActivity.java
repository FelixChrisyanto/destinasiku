package com.example.infopariwisata;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.graphics.text.LineBreaker;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 🔹 Inisialisasi komponen tampilan
        ImageView imgLarge = findViewById(R.id.imgLarge);
        TextView tvName = findViewById(R.id.tvDetailName);
        TextView tvLocation = findViewById(R.id.tvDetailLocation);
        TextView tvDescription = findViewById(R.id.tvDescription);
        RatingBar ratingBar = findViewById(R.id.ratingBar);
        EditText etReview = findViewById(R.id.etReview);
        Button btnSubmitReview = findViewById(R.id.btnSubmitReview);
        Button btnBack = findViewById(R.id.btnBack);
        Button btnShare = findViewById(R.id.btnShare);
        Button btnMaps = findViewById(R.id.btnMaps);

        // 🔹 Ambil data dari Intent
        int imageRes = getIntent().getIntExtra("image", 0);
        String name = getIntent().getStringExtra("name");
        String location = getIntent().getStringExtra("location");
        String description = getIntent().getStringExtra("description");

        // 🔹 Tampilkan data ke tampilan
        imgLarge.setImageResource(imageRes);
        tvName.setText(name);
        tvLocation.setText(location);
        tvDescription.setText(description);

        // 🔹 Justify teks deskripsi agar rata kanan-kiri
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            tvDescription.setJustificationMode(LineBreaker.JUSTIFICATION_MODE_INTER_WORD);
        } else {
            tvDescription.setTextAlignment(TextView.TEXT_ALIGNMENT_VIEW_START);
        }

        // 🟦 Ambil ulasan yang sudah disimpan (jika ada)
        SharedPreferences prefs = getSharedPreferences("UlasanPrefs", MODE_PRIVATE);
        float savedRating = prefs.getFloat("rating", 0);
        String savedReview = prefs.getString("review", "");

        // Jika ada data sebelumnya, tampilkan ke RatingBar & EditText
        if (savedRating > 0 || !savedReview.isEmpty()) {
            ratingBar.setRating(savedRating);
            etReview.setText(savedReview);
        }

        // 🔹 Tombol Kembali
        btnBack.setOnClickListener(v -> finish());

        // 🔹 Tombol Bagikan Info
        btnShare.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, name);
            shareIntent.putExtra(Intent.EXTRA_TEXT,
                    "Yuk kunjungi " + name + " di " + location + "!\n\n" + description);
            startActivity(Intent.createChooser(shareIntent, "Bagikan info wisata via"));
        });

        // 🔹 Tombol Lihat di Maps
        btnMaps.setOnClickListener(v -> {
            String query = Uri.encode(name + " " + location);
            Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + query);
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");
            startActivity(mapIntent);
        });

        // ⭐ Tombol Kirim Ulasan (Simpan ke SharedPreferences)
        btnSubmitReview.setOnClickListener(v -> {
            float ratingValue = ratingBar.getRating();
            String reviewText = etReview.getText().toString().trim();

            // 🔹 Validasi input
            if (ratingValue == 0) {
                Toast.makeText(this, "Silakan beri rating terlebih dahulu ⭐", Toast.LENGTH_SHORT).show();
            } else if (reviewText.isEmpty()) {
                Toast.makeText(this, "Tuliskan ulasan kamu dulu 😊", Toast.LENGTH_SHORT).show();
            } else {
                // 🔹 Simpan ke SharedPreferences
                SharedPreferences.Editor editor = prefs.edit();
                editor.putFloat("rating", ratingValue);
                editor.putString("review", reviewText);
                editor.apply();

                Toast.makeText(this,
                        "Ulasan tersimpan!\nRating: " + ratingValue + "⭐\nUlasan: " + reviewText,
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}
