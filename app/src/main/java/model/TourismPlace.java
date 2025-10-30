package model;

public class TourismPlace {
    private String name;
    private String location;
    private int imageResId;
    private String description;
    private boolean isFavorite; // 🩵 untuk status favorit

    // 🔹 Constructor lengkap
    public TourismPlace(String name, String location, int imageResId, String description) {
        this.name = name;
        this.location = location;
        this.imageResId = imageResId;
        this.description = description;
        this.isFavorite = false; // default belum favorit
    }

    // 🔹 Getter dan Setter
    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getDescription() {
        return description;
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }

    // 🔹 (Opsional) Biar gampang debug/log
    @Override
    public String toString() {
        return "TourismPlace{" +
                "name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", isFavorite=" + isFavorite +
                '}';
    }
}
