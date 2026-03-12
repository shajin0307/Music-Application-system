package com.spotify.model;

/**
 * Represents a music track in the system.
 * Demonstrates encapsulation with private fields and public getters.
 */
public class Track {
    private final String id;
    private final String title;
    private final String artistName;
    private final String albumTitle;
    private final int durationSeconds;
    private final String genre;
    private boolean liked;

    public Track(String id, String title, String artistName, String albumTitle, int durationSeconds, String genre) {
        this.id = id;
        this.title = title;
        this.artistName = artistName;
        this.albumTitle = albumTitle;
        this.durationSeconds = durationSeconds;
        this.genre = genre;
        this.liked = false;
    }

    // --- Getters (Encapsulation) ---
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getArtistName() { return artistName; }
    public String getAlbumTitle() { return albumTitle; }
    public int getDurationSeconds() { return durationSeconds; }
    public String getGenre() { return genre; }
    public boolean isLiked() { return liked; }

    public void setLiked(boolean liked) { this.liked = liked; }

    /**
     * Returns formatted duration string (mm:ss).
     */
    public String getFormattedDuration() {
        int minutes = durationSeconds / 60;
        int seconds = durationSeconds % 60;
        return String.format("%d:%02d", minutes, seconds);
    }

    @Override
    public String toString() {
        return String.format("%-35s %-25s %-25s %s", title, artistName, albumTitle, getFormattedDuration());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Track track = (Track) obj;
        return id.equals(track.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
