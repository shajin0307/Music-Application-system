package com.spotify.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a user of the Spotify system.
 * Demonstrates encapsulation and composition (User HAS-A Subscription, HAS-A
 * list of Playlists).
 */
public class User {
    private final String id;
    private final String username;
    private final String email;
    private Subscription subscription;
    private final List<Playlist> playlists;
    private final List<Track> likedTracks;
    private int skipsUsedThisHour;

    public User(String id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.subscription = Subscription.FREE;
        this.playlists = new ArrayList<>();
        this.likedTracks = new ArrayList<>();
        this.skipsUsedThisHour = 0;
    }

    // --- Getters (Encapsulation) ---
    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public Subscription getSubscription() {
        return subscription;
    }

    public List<Playlist> getPlaylists() {
        return Collections.unmodifiableList(playlists);
    }

    public List<Track> getLikedTracks() {
        return Collections.unmodifiableList(likedTracks);
    }

    // --- Subscription Management ---
    public void setSubscription(Subscription subscription) {
        this.subscription = subscription;
        this.skipsUsedThisHour = 0; // reset on plan change
    }

    // --- Playlist Management ---
    public void addPlaylist(Playlist playlist) {
        playlists.add(playlist);
    }

    public boolean removePlaylist(Playlist playlist) {
        return playlists.remove(playlist);
    }

    // --- Liked Tracks ---
    public void toggleLike(Track track) {
        if (likedTracks.contains(track)) {
            likedTracks.remove(track);
            track.setLiked(false);
        } else {
            likedTracks.add(track);
            track.setLiked(true);
        }
    }

    // --- Skip Logic ---
    public boolean canSkip() {
        if (subscription.hasUnlimitedSkips())
            return true;
        return skipsUsedThisHour < subscription.getMaxSkipsPerHour();
    }

    public void useSkip() {
        skipsUsedThisHour++;
    }

    public void resetSkips() {
        skipsUsedThisHour = 0;
    }

    public int getSkipsRemaining() {
        if (subscription.hasUnlimitedSkips())
            return -1;
        return Math.max(0, subscription.getMaxSkipsPerHour() - skipsUsedThisHour);
    }

    @Override
    public String toString() {
        return String.format("User: %s | Email: %s | Plan: %s", username, email, subscription.getDisplayName());
    }
}
