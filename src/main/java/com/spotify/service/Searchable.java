package com.spotify.service;

import com.spotify.model.Track;
import java.util.List;

/**
 * Interface for searchable services.
 * Demonstrates ABSTRACTION — defines a contract without implementation.
 * Any service that needs search capability must implement this interface
 * (Polymorphism).
 */
public interface Searchable {
    /**
     * Search for tracks matching the given query.
     * 
     * @param query Search query string
     * @return List of matching tracks
     */
    List<Track> search(String query);
}
