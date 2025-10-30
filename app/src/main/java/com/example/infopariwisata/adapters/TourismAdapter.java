package com.example.infopariwisata.adapters;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.infopariwisata.R;
import model.TourismPlace;

import java.util.List;

public class TourismAdapter extends RecyclerView.Adapter<TourismAdapter.ViewHolder> {

    // Callback interface
    public interface OnItemClickListener {
        void onItemClick(TourismPlace place);
    }

    private List<TourismPlace> placeList;
    private OnItemClickListener onItemClick;

    public TourismAdapter(List<TourismPlace> placeList, OnItemClickListener onItemClick) {
        this.placeList = placeList;
        this.onItemClick = onItemClick;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_place, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TourismPlace place = placeList.get(position);
        Context context = holder.itemView.getContext();

        // 🔹 SharedPreferences untuk simpan status love
        SharedPreferences prefs = context.getSharedPreferences("WishlistPrefs", Context.MODE_PRIVATE);
        boolean isFavorite = prefs.getBoolean(place.getName(), false);
        place.setFavorite(isFavorite);

        // 🔹 Tampilkan data
        holder.tvName.setText(place.getName());
        holder.tvLocation.setText(place.getLocation());
        holder.imgPlace.setImageResource(place.getImageResId());

        // 🔹 Set ikon love sesuai status
        holder.btnFavorite.setImageResource(
                isFavorite ? R.drawable.ic_favorite : R.drawable.ic_favorite_border
        );

        // 🔹 Klik item untuk buka detail
        holder.itemView.setOnClickListener(v -> {
            if (onItemClick != null) onItemClick.onItemClick(place);
        });

        // 🔹 Klik tombol love untuk toggle favorit
        holder.btnFavorite.setOnClickListener(v -> {
            boolean newFavoriteState = !place.isFavorite();
            place.setFavorite(newFavoriteState);

            // Simpan ke SharedPreferences
            SharedPreferences.Editor editor = prefs.edit();
            editor.putBoolean(place.getName(), newFavoriteState);
            editor.apply();

            // Update ikon
            holder.btnFavorite.setImageResource(
                    newFavoriteState ? R.drawable.ic_favorite : R.drawable.ic_favorite_border
            );

            // Pesan kecil
            String message = newFavoriteState ?
                    "Ditambahkan ke wishlist ❤️" :
                    "Dihapus dari wishlist 💔";
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return placeList != null ? placeList.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgPlace;
        TextView tvName, tvLocation;
        ImageButton btnFavorite;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgPlace = itemView.findViewById(R.id.imgPlace);
            tvName = itemView.findViewById(R.id.tvName);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            btnFavorite = itemView.findViewById(R.id.btnFavorite);
        }
    }
}
