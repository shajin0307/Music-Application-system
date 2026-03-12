package com.spotify.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a user-created playlist.
 * Demonstrates encapsulation and composition.
 */
public class Playlist {
    private final String id;
    private String name;
    private final String owner;
    private final List<Track> tracks;
    private final LocalDate createdDate;

    public Playlist(String id, String name, String owner) {
        this.id = id;
        this.name = name;
        this.owner = owner;
        this.tracks = new ArrayList<>();
        this.createdDate = LocalDate.now();
    }

    // --- Getters (Encapsulation) ---
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getOwner() {
        return owner;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public List<Track> getTracks() {
        return Collections.unmodifiableList(tracks);
    }

    // --- Mutators ---
    public void setName(String name) {
        this.name = name;
    }

    public boolean addTrack(Track track) {
        if (tracks.contains(track)) {
            return false; // Already exists
        }
        tracks.add(track);
        return true;
    }

    public boolean removeTrack(Track track) {
        return tracks.remove(track);
    }

    public int getTrackCount() {
        return tracks.size();
    }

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
        return String.format("%-25s %-15s %d tracks  %s", name, owner, tracks.size(), getFormattedTotalDuration());
    }
}
