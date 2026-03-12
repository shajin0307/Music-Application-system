package com.spotify.service;

import com.spotify.model.Track;
import java.util.List;

/**
 * Interface for anything that can play tracks.
 * Demonstrates ABSTRACTION — common contract for playback behavior.
 */
public interface Playable {
    void play(Track track);

    void pause();

    void resume();

    void stop();

    Track getCurrentTrack();

    boolean isPlaying();
}
