package com.spotify.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a music album containing tracks.
 * Demonstrates encapsulation and composition (Album HAS-A list of Tracks).
 */
public class Album {
    private final String id;
    private final String title;
    private final String artistName;
    private final int releaseYear;
    private final List<Track> tracks;

    public Album(String id, String title, String artistName, int releaseYear) {
        this.id = id;
        this.title = title;
        this.artistName = artistName;
        this.releaseYear = releaseYear;
        this.tracks = new ArrayList<>();
    }

    // --- Getters (Encapsulation) ---
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getArtistName() {
        return artistName;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    /**
     * Returns an unmodifiable view of the track list.
     */
    public List<Track> getTracks() {
        return Collections.unmodifiableList(tracks);
    }

    public void addTrack(Track track) {
        tracks.add(track);
    }

    /**
     * Calculates total album duration by summing all track durations.
     */
    public int getTotalDurationSeconds() {
        int total = 0;
        for (Track t : tracks) {
            total += t.getDurationSeconds();
        }
        return total;
    }

    public String getFormattedTotalDuration() {
        int total = getTotalDurationSeconds();
        int minutes = total / 60;
        int seconds = total % 60;
        return String.format("%d min %d sec", minutes, seconds);
    }

    @Override
    public String toString() {
        return String.format("%-30s %-25s %-6d %d tracks", title, artistName, releaseYear, tracks.size());
    }
}
