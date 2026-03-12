package com.spotify.service;

import com.spotify.model.Track;
import com.spotify.model.User;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Handles music playback simulation.
 * Implements Playable interface (Polymorphism — MusicPlayerService IS-A
 * Playable).
 * Demonstrates encapsulation with private state and public behavior methods.
 */
public class MusicPlayerService implements Playable {

    private Track currentTrack;
    private boolean playing;
    private final Queue<Track> queue;
    private final List<Track> recentlyPlayed;
    private final User user;

    public MusicPlayerService(User user) {
        this.user = user;
        this.currentTrack = null;
        this.playing = false;
        this.queue = new LinkedList<>();
        this.recentlyPlayed = new ArrayList<>();
    }

    // --- Playable Interface Implementation (Polymorphism) ---

    @Override
    public void play(Track track) {
        if (currentTrack != null) {
            recentlyPlayed.add(0, currentTrack);
            if (recentlyPlayed.size() > 20) {
                recentlyPlayed.remove(recentlyPlayed.size() - 1);
            }
        }
        this.currentTrack = track;
        this.playing = true;
    }

    @Override
    public void pause() {
        if (currentTrack != null) {
            this.playing = false;
        }
    }

    @Override
    public void resume() {
        if (currentTrack != null) {
            this.playing = true;
        }
    }

    @Override
    public void stop() {
        if (currentTrack != null) {
            recentlyPlayed.add(0, currentTrack);
        }
        this.currentTrack = null;
        this.playing = false;
    }

    @Override
    public Track getCurrentTrack() {
        return currentTrack;
    }

    @Override
    public boolean isPlaying() {
        return playing;
    }

    // --- Queue Management ---

    public void addToQueue(Track track) {
        queue.add(track);
    }

    public Track playNext() {
        if (!queue.isEmpty()) {
            Track next = queue.poll();
            play(next);
            return next;
        }
        return null;
    }

    public Queue<Track> getQueue() {
        return new LinkedList<>(queue);
    }

    public void clearQueue() {
        queue.clear();
    }

    /**
     * Skip to next track — respects subscription skip limits.
     * Returns true if skip was successful, false if limit reached.
     */
    public boolean skip() {
        if (!user.canSkip()) {
            return false;
        }
        user.useSkip();
        if (!queue.isEmpty()) {
            playNext();
        } else {
            stop();
        }
        return true;
    }

    public List<Track> getRecentlyPlayed() {
        return new ArrayList<>(recentlyPlayed);
    }

    /**
     * Simulates playback with a visual progress bar for the console.
     * This method blocks for a short duration to simulate real playback.
     */
    public void simulatePlayback() {
        if (currentTrack == null || !playing)
            return;

        int totalDuration = currentTrack.getDurationSeconds();
        int barWidth = 30;
        String CYAN = "\u001B[36m";
        String GREEN = "\u001B[32m";
        String YELLOW = "\u001B[33m";
        String RESET = "\u001B[0m";
        String BOLD = "\u001B[1m";

        System.out.println();
        System.out.println(BOLD + GREEN + "  ♫ Now Playing: " + currentTrack.getTitle() + RESET);
        System.out.println(CYAN + "    Artist: " + currentTrack.getArtistName() + RESET);
        System.out.println(CYAN + "    Album:  " + currentTrack.getAlbumTitle() + RESET);
        System.out.println();

        // Simulate 10 steps of the progress bar (fast for demo)
        for (int i = 0; i <= 10; i++) {
            int elapsed = (totalDuration * i) / 10;
            int filledBars = (barWidth * i) / 10;
            int emptyBars = barWidth - filledBars;

            StringBuilder bar = new StringBuilder();
            bar.append("    ").append(GREEN);
            for (int j = 0; j < filledBars; j++)
                bar.append("█");
            bar.append(RESET);
            for (int j = 0; j < emptyBars; j++)
                bar.append("░");

            int elMin = elapsed / 60;
            int elSec = elapsed % 60;
            int totMin = totalDuration / 60;
            int totSec = totalDuration % 60;
            bar.append(String.format("  %d:%02d / %d:%02d", elMin, elSec, totMin, totSec));

            System.out.print("\r" + bar.toString());

            try {
                Thread.sleep(300); // 300ms per step = 3 seconds total animation
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println();
        System.out.println(YELLOW + "    ✓ Track played successfully!" + RESET);
        System.out.println();
    }
}
