package com.spotify.service;

import com.spotify.model.Playlist;
import com.spotify.model.Track;
import com.spotify.model.User;
import java.util.List;

/**
 * Service to manage user playlists.
 * Demonstrates encapsulation and delegation — delegates storage to User model.
 */
public class PlaylistService {

    private final User user;
    private int nextPlaylistId;

    public PlaylistService(User user) {
        this.user = user;
        this.nextPlaylistId = 1;
    }

    /**
     * Creates a new playlist for the user.
     * 
     * @param name Playlist name
     * @return The created Playlist
     */
    public Playlist createPlaylist(String name) {
        String id = "PL" + String.format("%03d", nextPlaylistId++);
        Playlist playlist = new Playlist(id, name, user.getUsername());
        user.addPlaylist(playlist);
        return playlist;
    }

    /**
     * Deletes a playlist by index (0-based).
     * 
     * @param index Index of the playlist in user's list
     * @return true if deleted, false if index invalid
     */
    public boolean deletePlaylist(int index) {
        List<Playlist> playlists = user.getPlaylists();
        if (index < 0 || index >= playlists.size())
            return false;
        Playlist playlist = playlists.get(index);
        return user.removePlaylist(playlist);
    }

    /**
     * Renames a playlist by index.
     * 
     * @return true if renamed, false if index invalid
     */
    public boolean renamePlaylist(int index, String newName) {
        List<Playlist> playlists = user.getPlaylists();
        if (index < 0 || index >= playlists.size())
            return false;
        playlists.get(index).setName(newName);
        return true;
    }

    /**
     * Adds a track to a specific playlist.
     * 
     * @return true if added, false if track already exists or index invalid
     */
    public boolean addTrackToPlaylist(int playlistIndex, Track track) {
        List<Playlist> playlists = user.getPlaylists();
        if (playlistIndex < 0 || playlistIndex >= playlists.size())
            return false;
        return playlists.get(playlistIndex).addTrack(track);
    }

    /**
     * Removes a track from a specific playlist.
     * 
     * @return true if removed
     */
    public boolean removeTrackFromPlaylist(int playlistIndex, int trackIndex) {
        List<Playlist> playlists = user.getPlaylists();
        if (playlistIndex < 0 || playlistIndex >= playlists.size())
            return false;
        Playlist playlist = playlists.get(playlistIndex);
        List<Track> tracks = playlist.getTracks();
        if (trackIndex < 0 || trackIndex >= tracks.size())
            return false;
        Track track = tracks.get(trackIndex);
        return playlist.removeTrack(track);
    }

    /**
     * Returns all user playlists.
     */
    public List<Playlist> getAllPlaylists() {
        return user.getPlaylists();
    }

    /**
     * Gets a playlist by index.
     */
    public Playlist getPlaylist(int index) {
        List<Playlist> playlists = user.getPlaylists();
        if (index < 0 || index >= playlists.size())
            return null;
        return playlists.get(index);
    }
}
