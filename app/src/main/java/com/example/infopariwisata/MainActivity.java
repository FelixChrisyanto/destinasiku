package com.example.infopariwisata;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.infopariwisata.adapters.TourismAdapter;
import model.TourismPlace;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TourismAdapter adapter;
    private List<TourismPlace> placeList;
    private boolean showingFavorites = false; // 🔹 penanda apakah sedang menampilkan favorit
    private EditText etSearch; // 🔍 kolom pencarian
    private Button btnWishlist; // ❤️ tombol wishlist

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 🔹 Inisialisasi komponen
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        etSearch = findViewById(R.id.etSearch);
        btnWishlist = findViewById(R.id.btnWishlist);

        // 🔹 Ambil semua data tempat wisata
        placeList = getTourismPlaces();
        setRecyclerAdapter(placeList);

        // 🔍 Fitur pencarian destinasi (realtime)
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterDestinations(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // ❤️ Tombol untuk menampilkan atau mengembalikan daftar favorit
        btnWishlist.setOnClickListener(v -> {
            if (!showingFavorites) {
                List<TourismPlace> favPlaces = getFavoritePlaces();
                if (favPlaces.isEmpty()) {
                    Toast.makeText(this, "Belum ada tempat favorit 😅", Toast.LENGTH_SHORT).show();
                } else {
                    setRecyclerAdapter(favPlaces);
                    Toast.makeText(this, "Menampilkan tempat favorit ❤️", Toast.LENGTH_SHORT).show();
                    btnWishlist.setText("⬅️ Tampilkan Semua");
                    showingFavorites = true;
                }
            } else {
                setRecyclerAdapter(placeList);
                btnWishlist.setText("❤️ Lihat Wishlist");
                showingFavorites = false;
            }
        });
    }

    // 🔹 Fungsi menampilkan data ke RecyclerView
    private void setRecyclerAdapter(List<TourismPlace> list) {
        adapter = new TourismAdapter(list, place -> {
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("image", place.getImageResId());
            intent.putExtra("name", place.getName());
            intent.putExtra("location", place.getLocation());
            intent.putExtra("description", place.getDescription());
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);
    }

    // 🔍 Fungsi filter pencarian
    private void filterDestinations(String query) {
        List<TourismPlace> filteredList = new ArrayList<>();
        for (TourismPlace place : placeList) {
            if (place.getName().toLowerCase().contains(query.toLowerCase()) ||
                    place.getLocation().toLowerCase().contains(query.toLowerCase())) {
                filteredList.add(place);
            }
        }
        setRecyclerAdapter(filteredList);
    }

    // 🔹 Daftar tempat wisata (data statis)
    private List<TourismPlace> getTourismPlaces() {
        List<TourismPlace> list = new ArrayList<>();

        list.add(new TourismPlace(
                "Pantai Balekambang",
                "Malang",
                R.drawable.balekambang,
                "Pantai Balekambang merupakan salah satu destinasi wisata paling populer di Kabupaten Malang, Jawa Timur, yang terletak sekitar 60 kilometer di arah selatan Kota Malang, tepatnya di Desa Srigonco, Kecamatan Bantur. "
                        + "Pantai ini dikenal memiliki keindahan alam yang menakjubkan, dengan garis pantai yang panjang, pasir putih yang lembut, serta air laut biru jernih yang berpadu dengan deburan ombak khas pantai selatan. "
                        + "Pemandangan yang memukau ini menjadikan Balekambang sering disebut sebagai 'Tanah Lot-nya Malang,' karena di kawasan pantai terdapat sebuah pura megah bernama Pura Amerta Jati yang berdiri di atas sebuah pulau karang kecil bernama Pulau Ismoyo. "
                        + "Pulau tersebut dihubungkan dengan daratan utama melalui jembatan beton sepanjang sekitar 100 meter, yang memungkinkan pengunjung berjalan kaki menuju pura sambil menikmati semilir angin laut dan pemandangan indah di sekitarnya. "
                        + "Selain keindahan puranya, Pantai Balekambang juga menawarkan beragam aktivitas wisata menarik. Wisatawan dapat berenang di area yang aman, berkemah di pinggir pantai, menikmati kuliner khas laut di warung sekitar, hingga menyaksikan matahari terbenam yang menakjubkan di ufuk barat. "
                        + "Fasilitas di Pantai Balekambang pun cukup lengkap, mulai dari area parkir luas, tempat ibadah, penginapan, hingga area bermain anak. "
                        + "Dengan perpaduan antara panorama alam, nilai budaya, dan suasana tenang, Pantai Balekambang menjadi tempat yang sempurna untuk berlibur, berfoto, atau sekadar menikmati keindahan alam bersama keluarga dan teman-teman."
        ));

        list.add(new TourismPlace(
                "Coban Rondo",
                "Batu",
                R.drawable.coban_rondo,
                "Coban Rondo adalah salah satu objek wisata alam paling terkenal di Kabupaten Malang, Jawa Timur. Air terjun ini terletak di Desa Pandesari, Kecamatan Pujon, sekitar 20 kilometer dari Kota Batu atau sekitar 32 kilometer dari pusat Kota Malang. "
                        + "Dengan ketinggian mencapai sekitar 84 meter, Coban Rondo menyuguhkan panorama alam yang memukau dengan udara sejuk khas pegunungan, suara gemericik air yang menenangkan, serta pemandangan hutan pinus yang rindang di sekitarnya. "
                        + "Nama 'Coban Rondo' berasal dari bahasa Jawa, di mana 'Coban' berarti air terjun dan 'Rondo' berarti janda. Legenda setempat menceritakan bahwa air terjun ini dinamai demikian karena kisah tragis seorang wanita bernama Dewi Anjarwati yang menjadi janda setelah suaminya gugur dalam perkelahian saat mereka dalam perjalanan menuju tempat ini. "
                        + "Selain menikmati keindahan air terjun utama, kawasan wisata Coban Rondo kini juga telah dikembangkan menjadi tempat rekreasi keluarga yang lengkap. "
                        + "Pengunjung dapat menikmati berbagai fasilitas dan aktivitas seru, seperti labirin taman hijau, flying fox, berkuda, berkemah, dan off-road adventure. "
                        + "Coban Rondo juga menjadi lokasi favorit bagi para pecinta fotografi, karena keindahan air terjun yang jatuh dari tebing tinggi berpadu indah dengan pepohonan hijau dan kabut tipis yang sering muncul di pagi hari. "
                        + "Fasilitas pendukung seperti area parkir, mushola, warung makan, dan penginapan di sekitar lokasi juga tersedia untuk kenyamanan wisatawan. "
                        + "Dengan keindahan alamnya yang menawan, udara pegunungan yang segar, serta kisah legenda yang menarik, Coban Rondo menjadi salah satu destinasi wisata unggulan di Malang Raya yang wajib dikunjungi oleh siapa pun yang ingin merasakan ketenangan dan pesona alam Jawa Timur."
        ));

        list.add(new TourismPlace(
                "Jatim Park 2",
                "Batu",
                R.drawable.jatimpark2,
                "Jatim Park 2 merupakan salah satu destinasi wisata edukatif dan rekreasi terkenal yang berada di Kota Batu, Jawa Timur. Lokasinya terletak di Jalan Oro-Oro Ombo, sekitar 20 kilometer dari pusat Kota Malang. "
                        + "Tempat wisata ini mengusung konsep perpaduan antara pendidikan, hiburan, dan konservasi alam dalam satu kawasan yang luas dan modern. "
                        + "Kawasan Jatim Park 2 terbagi menjadi tiga area utama, yaitu Museum Satwa, Batu Secret Zoo, dan Eco Green Park. "
                        + "Di Museum Satwa, pengunjung dapat melihat berbagai koleksi fosil, diorama, dan replika hewan dari berbagai belahan dunia yang ditata secara menarik dan edukatif. "
                        + "Sementara itu, Batu Secret Zoo menghadirkan kebun binatang modern dengan berbagai satwa dari dalam dan luar negeri seperti harimau putih, singa, zebra, jerapah, hingga berbagai jenis reptil dan burung. "
                        + "Lingkungannya yang bersih dan terawat membuat pengunjung dapat menjelajahi area dengan nyaman sambil mengenal berbagai spesies hewan. "
                        + "Selain melihat satwa, pengunjung juga dapat menikmati berbagai wahana permainan dan area edukatif yang mengajarkan pentingnya menjaga kelestarian hewan dan habitatnya. "
                        + "Area ketiga, yaitu Eco Green Park, menawarkan konsep wisata ramah lingkungan. Di sini, pengunjung diajak untuk memahami pentingnya menjaga kelestarian alam melalui berbagai wahana interaktif dan edukatif. "
                        + "Selain ketiga area utama tersebut, Jatim Park 2 juga dilengkapi dengan Hotel Pohon Inn, sebuah hotel unik dengan desain menyerupai batang pohon besar yang memberikan suasana menginap alami dan berbeda dari biasanya. "
                        + "Dengan udara sejuk khas pegunungan Batu, konsep wisata edukatif yang menarik, serta fasilitas yang lengkap, Jatim Park 2 menjadi destinasi favorit bagi wisata keluarga maupun pelajar."
        ));

        list.add(new TourismPlace(
                "Museum Angkut",
                "Batu",
                R.drawable.museum_angkut,
                "Museum Angkut merupakan salah satu destinasi wisata unik dan populer di Kota Batu, Jawa Timur. Terletak di Jalan Terusan Sultan Agung No. 2, Museum Angkut menjadi tempat wisata bertema transportasi pertama dan terbesar di Indonesia. "
                        + "Dengan luas area sekitar 3,8 hektar, museum ini menampilkan berbagai jenis alat transportasi dari berbagai zaman dan negara, mulai dari kendaraan tradisional hingga modern. "
                        + "Museum ini terbagi menjadi beberapa zona tematik yang menggambarkan perkembangan transportasi dari waktu ke waktu. "
                        + "Zona Edukasi menampilkan sejarah dan evolusi alat transportasi dunia, Zona Gangster Town dan Broadway Street menghadirkan suasana kota Amerika tahun 1920-an, sementara Zona Eropa dan Zona Hollywood menampilkan gaya khas masing-masing negara. "
                        + "Selain koleksi kendaraan, pengunjung juga dapat menikmati suasana berbagai kota dunia yang direplikasi dengan sangat menarik. "
                        + "Di luar area utama terdapat Pasar Apung Nusantara yang menyajikan kuliner khas Indonesia. "
                        + "Dengan perpaduan antara edukasi, hiburan, dan budaya, Museum Angkut menjadi destinasi favorit wisatawan lokal maupun mancanegara."
        ));

        return list;
    }

    // 🔹 Ambil daftar tempat yang di-love dari SharedPreferences
    private List<TourismPlace> getFavoritePlaces() {
        SharedPreferences favPrefs = getSharedPreferences("WishlistPrefs", MODE_PRIVATE);
        List<TourismPlace> favorites = new ArrayList<>();

        for (TourismPlace place : getTourismPlaces()) {
            if (favPrefs.getBoolean(place.getName(), false)) {
                favorites.add(place);
            }
        }
        return favorites;
    }

    // 🔹 Refresh data setiap kembali dari halaman detail
    @Override
    protected void onResume() {
        super.onResume();
        if (showingFavorites) {
            setRecyclerAdapter(getFavoritePlaces());
        } else {
            setRecyclerAdapter(placeList);
        }
    }
}
