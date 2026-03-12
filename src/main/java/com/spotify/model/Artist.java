package com.spotify.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a music artist.
 * Demonstrates encapsulation with immutable album list exposed via unmodifiable
 * view.
 */
public class Artist {
    private final String id;
    private final String name;
    private final String genre;
    private final long monthlyListeners;
    private final List<Album> albums;

    public Artist(String id, String name, String genre, long monthlyListeners) {
        this.id = id;
        this.name = name;
        this.genre = genre;
        this.monthlyListeners = monthlyListeners;
        this.albums = new ArrayList<>();
    }

    // --- Getters (Encapsulation) ---
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public long getMonthlyListeners() {
        return monthlyListeners;
    }

    /**
     * Returns an unmodifiable view of the albums (encapsulation — prevents external
     * mutation).
     */
    public List<Album> getAlbums() {
        return Collections.unmodifiableList(albums);
    }

    public void addAlbum(Album album) {
        albums.add(album);
    }

    /**
     * Formats monthly listeners with K/M suffixes.
     */
    public String getFormattedListeners() {
        if (monthlyListeners >= 1_000_000) {
            return String.format("%.1fM", monthlyListeners / 1_000_000.0);
        } else if (monthlyListeners >= 1_000) {
            return String.format("%.1fK", monthlyListeners / 1_000.0);
        }
        return String.valueOf(monthlyListeners);
    }

    @Override
    public String toString() {
        return String.format("%-25s %-15s %s listeners", name, genre, getFormattedListeners());
    }
}
