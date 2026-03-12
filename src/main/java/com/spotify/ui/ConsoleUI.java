package com.spotify.ui;

import com.spotify.model.*;
import com.spotify.service.*;
import java.util.List;
import java.util.Scanner;

/**
 * Interactive console-based user interface for the Spotify Music System.
 * Demonstrates COMPOSITION — ConsoleUI HAS-A reference to all services.
 * Demonstrates DELEGATION — all business logic is delegated to service classes.
 */
public class ConsoleUI {

    // ANSI Color Constants
    private static final String RESET = "\u001B[0m";
    private static final String BOLD = "\u001B[1m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";
    private static final String MAGENTA = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";
    private static final String WHITE = "\u001B[37m";

    // Services (Composition)
    private final MusicLibrary library;
    private final MusicPlayerService player;
    private final PlaylistService playlistService;
    private final SubscriptionService subscriptionService;
    private final ArtistService artistService;
    private final User user;
    private final Scanner scanner;

    public ConsoleUI(MusicLibrary library, MusicPlayerService player, PlaylistService playlistService,
            SubscriptionService subscriptionService, ArtistService artistService, User user) {
        this.library = library;
        this.player = player;
        this.playlistService = playlistService;
        this.subscriptionService = subscriptionService;
        this.artistService = artistService;
        this.user = user;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Starts the application — shows banner and main menu loop.
     */
    public void start() {
        printBanner();
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("  Enter your choice: ");
            switch (choice) {
                case 1:
                    musicPlayerMenu();
                    break;
                case 2:
                    playlistMenu();
                    break;
                case 3:
                    artistAlbumMenu();
                    break;
                case 4:
                    subscriptionMenu();
                    break;
                case 5:
                    profileMenu();
                    break;
                case 6:
                    searchMenu();
                    break;
                case 0:
                    running = false;
                    printGoodbye();
                    break;
                default:
                    printError("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    // =====================================================================
    // BANNER & MAIN MENU
    // =====================================================================

    private void printBanner() {
        System.out.println();
        System.out
                .println(BOLD + GREEN + "  ╔═══════════════════════════════════════════════════════════════╗" + RESET);
        System.out
                .println(BOLD + GREEN + "  ║                                                               ║" + RESET);
        System.out.println(BOLD + GREEN + "  ║" + CYAN
                + "    ███████╗██████╗  ██████╗ ████████╗██╗███████╗██╗   ██╗    " + GREEN + "║" + RESET);
        System.out.println(BOLD + GREEN + "  ║" + CYAN
                + "    ██╔════╝██╔══██╗██╔═══██╗╚══██╔══╝██║██╔════╝╚██╗ ██╔╝    " + GREEN + "║" + RESET);
        System.out.println(BOLD + GREEN + "  ║" + CYAN
                + "    ███████╗██████╔╝██║   ██║   ██║   ██║█████╗   ╚████╔╝     " + GREEN + "║" + RESET);
        System.out.println(BOLD + GREEN + "  ║" + CYAN
                + "    ╚════██║██╔═══╝ ██║   ██║   ██║   ██║██╔══╝    ╚██╔╝      " + GREEN + "║" + RESET);
        System.out.println(BOLD + GREEN + "  ║" + CYAN
                + "    ███████║██║     ╚██████╔╝   ██║   ██║██║        ██║       " + GREEN + "║" + RESET);
        System.out.println(BOLD + GREEN + "  ║" + CYAN
                + "    ╚══════╝╚═╝      ╚═════╝    ╚═╝   ╚═╝╚═╝        ╚═╝       " + GREEN + "║" + RESET);
        System.out
                .println(BOLD + GREEN + "  ║                                                               ║" + RESET);
        System.out.println(BOLD + GREEN + "  ║" + YELLOW
                + "           ♫  Your Music, Your Way  ♫                          " + GREEN + "║" + RESET);
        System.out
                .println(BOLD + GREEN + "  ║                                                               ║" + RESET);
        System.out
                .println(BOLD + GREEN + "  ╚═══════════════════════════════════════════════════════════════╝" + RESET);
        System.out.println();
        System.out.println(CYAN + "  Welcome, " + BOLD + user.getUsername() + RESET + CYAN + "! Plan: " + GREEN
                + user.getSubscription().getDisplayName() + RESET);
        System.out.println(CYAN + "  Library: " + RESET + library.getAllTracks().size() + " tracks | " +
                library.getAllAlbums().size() + " albums | " + library.getAllArtists().size() + " artists");
        System.out.println();
    }

    private void printMainMenu() {
        System.out.println(BOLD + CYAN + "  ┌─────────────────────────────────────┐" + RESET);
        System.out.println(BOLD + CYAN + "  │          ♫  MAIN MENU  ♫            │" + RESET);
        System.out.println(BOLD + CYAN + "  ├─────────────────────────────────────┤" + RESET);
        System.out.println(
                CYAN + "  │  " + GREEN + "1." + RESET + " 🎵  Music Player              " + CYAN + "│" + RESET);
        System.out.println(
                CYAN + "  │  " + GREEN + "2." + RESET + " 📋  Playlists                  " + CYAN + "│" + RESET);
        System.out.println(
                CYAN + "  │  " + GREEN + "3." + RESET + " 🎤  Artists & Albums            " + CYAN + "│" + RESET);
        System.out.println(
                CYAN + "  │  " + GREEN + "4." + RESET + " 💳  Subscription                " + CYAN + "│" + RESET);
        System.out.println(
                CYAN + "  │  " + GREEN + "5." + RESET + " 👤  My Profile                  " + CYAN + "│" + RESET);
        System.out.println(
                CYAN + "  │  " + GREEN + "6." + RESET + " 🔍  Search                      " + CYAN + "│" + RESET);
        System.out.println(
                CYAN + "  │  " + RED + "0." + RESET + " 🚪  Exit                        " + CYAN + "│" + RESET);
        System.out.println(BOLD + CYAN + "  └─────────────────────────────────────┘" + RESET);

        // Show now playing status
        if (player.getCurrentTrack() != null) {
            String status = player.isPlaying() ? "▶ Playing" : "⏸ Paused";
            System.out.println(GREEN + "  ♫ " + status + ": " + BOLD + player.getCurrentTrack().getTitle() +
                    RESET + GREEN + " - " + player.getCurrentTrack().getArtistName() + RESET);
        }
    }

    // =====================================================================
    // 1. MUSIC PLAYER MENU
    // =====================================================================

    private void musicPlayerMenu() {
        boolean running = true;
        while (running) {
            System.out.println();
            printSectionHeader("MUSIC PLAYER");
            System.out.println(
                    CYAN + "  │  " + GREEN + "1." + RESET + " Browse All Tracks             " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + GREEN + "2." + RESET + " Browse by Genre                " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + GREEN + "3." + RESET + " Now Playing                    " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + GREEN + "4." + RESET + " Pause / Resume                 " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + GREEN + "5." + RESET + " Skip Track                     " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + GREEN + "6." + RESET + " View Queue                     " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + GREEN + "7." + RESET + " Recently Played                " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + RED + "0." + RESET + " Back to Main Menu              " + CYAN + "│" + RESET);
            printMenuBottom();

            int choice = readInt("  Enter your choice: ");
            switch (choice) {
                case 1:
                    browseAllTracks();
                    break;
                case 2:
                    browseByGenre();
                    break;
                case 3:
                    showNowPlaying();
                    break;
                case 4:
                    pauseResume();
                    break;
                case 5:
                    skipTrack();
                    break;
                case 6:
                    viewQueue();
                    break;
                case 7:
                    viewRecentlyPlayed();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    printError("Invalid choice.");
            }
        }
    }

    private void browseAllTracks() {
        List<Track> tracks = library.getAllTracks();
        System.out.println();
        printSectionHeader("ALL TRACKS (" + tracks.size() + ")");
        printTrackList(tracks);
        System.out.println();
        System.out.println(YELLOW + "  Enter track number to play, 'q' to add to queue, or 0 to go back:" + RESET);
        String input = readString("  > ");
        if (input.startsWith("q")) {
            int idx = readInt("  Enter track number to add to queue: ") - 1;
            if (idx >= 0 && idx < tracks.size()) {
                player.addToQueue(tracks.get(idx));
                printSuccess("Added '" + tracks.get(idx).getTitle() + "' to queue!");
            } else {
                printError("Invalid track number.");
            }
        } else {
            try {
                int idx = Integer.parseInt(input) - 1;
                if (idx == -1)
                    return;
                if (idx >= 0 && idx < tracks.size()) {
                    player.play(tracks.get(idx));
                    player.simulatePlayback();
                } else {
                    printError("Invalid track number.");
                }
            } catch (NumberFormatException e) {
                printError("Invalid input.");
            }
        }
    }

    private void browseByGenre() {
        List<String> genres = library.getAllGenres();
        System.out.println();
        printSectionHeader("GENRES");
        for (int i = 0; i < genres.size(); i++) {
            System.out.printf("  %s%d.%s %s%n", GREEN, i + 1, RESET, genres.get(i));
        }
        printMenuBottom();

        int choice = readInt("  Select genre: ") - 1;
        if (choice >= 0 && choice < genres.size()) {
            List<Track> tracks = library.getTracksByGenre(genres.get(choice));
            System.out.println();
            printSectionHeader(genres.get(choice).toUpperCase() + " TRACKS (" + tracks.size() + ")");
            printTrackList(tracks);

            int trackChoice = readInt("  Enter track number to play (0 to go back): ") - 1;
            if (trackChoice >= 0 && trackChoice < tracks.size()) {
                player.play(tracks.get(trackChoice));
                player.simulatePlayback();
            }
        } else {
            printError("Invalid genre selection.");
        }
    }

    private void showNowPlaying() {
        Track current = player.getCurrentTrack();
        if (current == null) {
            printError("No track is currently playing.");
            return;
        }
        System.out.println();
        System.out.println(BOLD + GREEN + "  ╔═══════════════════════════════════════════╗" + RESET);
        System.out.println(BOLD + GREEN + "  ║          ♫  NOW PLAYING  ♫                ║" + RESET);
        System.out.println(BOLD + GREEN + "  ╚═══════════════════════════════════════════╝" + RESET);
        System.out.println(BOLD + WHITE + "    Title:    " + RESET + current.getTitle());
        System.out.println(CYAN + "    Artist:   " + RESET + current.getArtistName());
        System.out.println(CYAN + "    Album:    " + RESET + current.getAlbumTitle());
        System.out.println(CYAN + "    Duration: " + RESET + current.getFormattedDuration());
        System.out.println(CYAN + "    Genre:    " + RESET + current.getGenre());
        System.out.println(CYAN + "    Status:   " + RESET
                + (player.isPlaying() ? GREEN + "▶ Playing" : YELLOW + "⏸ Paused") + RESET);
        System.out.println(CYAN + "    Liked:    " + RESET + (current.isLiked() ? GREEN + "♥ Yes" : "♡ No") + RESET);
        System.out.println();

        System.out.println(YELLOW + "  [L] Like/Unlike  [S] Stop  [Any] Back" + RESET);
        String input = readString("  > ").toLowerCase();
        if (input.equals("l")) {
            user.toggleLike(current);
            printSuccess(current.isLiked() ? "Liked '" + current.getTitle() + "'!"
                    : "Unliked '" + current.getTitle() + "'.");
        } else if (input.equals("s")) {
            player.stop();
            printSuccess("Playback stopped.");
        }
    }

    private void pauseResume() {
        if (player.getCurrentTrack() == null) {
            printError("No track loaded.");
            return;
        }
        if (player.isPlaying()) {
            player.pause();
            printSuccess("Paused: " + player.getCurrentTrack().getTitle());
        } else {
            player.resume();
            printSuccess("Resumed: " + player.getCurrentTrack().getTitle());
        }
    }

    private void skipTrack() {
        if (player.getCurrentTrack() == null) {
            printError("No track is playing.");
            return;
        }
        boolean skipped = player.skip();
        if (skipped) {
            if (player.getCurrentTrack() != null) {
                printSuccess("Skipped to: " + player.getCurrentTrack().getTitle());
                player.simulatePlayback();
            } else {
                printSuccess("Queue is empty. Playback stopped.");
            }
        } else {
            int remaining = user.getSkipsRemaining();
            printError("Skip limit reached! You have " + remaining + " skips remaining this hour.");
            printInfo("Upgrade to Premium for unlimited skips.");
        }
    }

    private void viewQueue() {
        var queue = player.getQueue();
        if (queue.isEmpty()) {
            printInfo("Queue is empty. Browse tracks and add them to the queue!");
            return;
        }
        System.out.println();
        printSectionHeader("PLAY QUEUE (" + queue.size() + " tracks)");
        int idx = 1;
        for (Track t : queue) {
            System.out.printf("  %s%d.%s %-35s %-20s %s%n", GREEN, idx++, RESET,
                    t.getTitle(), t.getArtistName(), t.getFormattedDuration());
        }
        printMenuBottom();
    }

    private void viewRecentlyPlayed() {
        List<Track> recent = player.getRecentlyPlayed();
        if (recent.isEmpty()) {
            printInfo("No recently played tracks yet.");
            return;
        }
        System.out.println();
        printSectionHeader("RECENTLY PLAYED");
        printTrackList(recent);
        printMenuBottom();
    }

    // =====================================================================
    // 2. PLAYLIST MENU
    // =====================================================================

    private void playlistMenu() {
        boolean running = true;
        while (running) {
            System.out.println();
            printSectionHeader("PLAYLISTS");
            System.out.println(
                    CYAN + "  │  " + GREEN + "1." + RESET + " View My Playlists              " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + GREEN + "2." + RESET + " Create New Playlist             " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + GREEN + "3." + RESET + " Add Track to Playlist           " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + GREEN + "4." + RESET + " Remove Track from Playlist      " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + GREEN + "5." + RESET + " Rename Playlist                 " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + GREEN + "6." + RESET + " Delete Playlist                 " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + GREEN + "7." + RESET + " Play Playlist                   " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + RED + "0." + RESET + " Back to Main Menu              " + CYAN + "│" + RESET);
            printMenuBottom();

            int choice = readInt("  Enter your choice: ");
            switch (choice) {
                case 1:
                    viewPlaylists();
                    break;
                case 2:
                    createPlaylist();
                    break;
                case 3:
                    addTrackToPlaylist();
                    break;
                case 4:
                    removeTrackFromPlaylist();
                    break;
                case 5:
                    renamePlaylist();
                    break;
                case 6:
                    deletePlaylist();
                    break;
                case 7:
                    playPlaylist();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    printError("Invalid choice.");
            }
        }
    }

    private void viewPlaylists() {
        List<Playlist> playlists = playlistService.getAllPlaylists();
        if (playlists.isEmpty()) {
            printInfo("You don't have any playlists yet. Create one!");
            return;
        }
        System.out.println();
        printSectionHeader("MY PLAYLISTS (" + playlists.size() + ")");
        for (int i = 0; i < playlists.size(); i++) {
            Playlist p = playlists.get(i);
            System.out.printf("  %s%d.%s %-25s %d tracks  %s%n", GREEN, i + 1, RESET,
                    p.getName(), p.getTrackCount(), p.getFormattedTotalDuration());
        }
        printMenuBottom();

        int idx = readInt("  Enter playlist number to view details (0 to go back): ") - 1;
        if (idx >= 0 && idx < playlists.size()) {
            viewPlaylistDetails(playlists.get(idx));
        }
    }

    private void viewPlaylistDetails(Playlist playlist) {
        System.out.println();
        System.out.println(BOLD + GREEN + "  ╔═══════════════════════════════════════════╗" + RESET);
        System.out.printf(BOLD + GREEN + "  ║  📋 %-38s ║%n" + RESET, playlist.getName());
        System.out.println(BOLD + GREEN + "  ╚═══════════════════════════════════════════╝" + RESET);
        System.out.println(CYAN + "    Owner:    " + RESET + playlist.getOwner());
        System.out.println(CYAN + "    Created:  " + RESET + playlist.getCreatedDate());
        System.out.println(CYAN + "    Tracks:   " + RESET + playlist.getTrackCount());
        System.out.println(CYAN + "    Duration: " + RESET + playlist.getFormattedTotalDuration());
        System.out.println();
        if (!playlist.getTracks().isEmpty()) {
            printTrackList(playlist.getTracks());
        } else {
            printInfo("This playlist is empty.");
        }
    }

    private void createPlaylist() {
        String name = readString("  Enter playlist name: ");
        if (name.isEmpty()) {
            printError("Playlist name cannot be empty.");
            return;
        }
        Playlist created = playlistService.createPlaylist(name);
        printSuccess("Playlist '" + created.getName() + "' created successfully!");
    }

    private void addTrackToPlaylist() {
        List<Playlist> playlists = playlistService.getAllPlaylists();
        if (playlists.isEmpty()) {
            printError("No playlists found. Create one first!");
            return;
        }

        // Show playlists
        System.out.println(YELLOW + "  Select playlist:" + RESET);
        for (int i = 0; i < playlists.size(); i++) {
            System.out.printf("  %s%d.%s %s%n", GREEN, i + 1, RESET, playlists.get(i).getName());
        }
        int playlistIdx = readInt("  Playlist number: ") - 1;
        if (playlistIdx < 0 || playlistIdx >= playlists.size()) {
            printError("Invalid playlist selection.");
            return;
        }

        // Show tracks
        List<Track> tracks = library.getAllTracks();
        printTrackList(tracks);
        int trackIdx = readInt("  Track number to add: ") - 1;
        if (trackIdx < 0 || trackIdx >= tracks.size()) {
            printError("Invalid track selection.");
            return;
        }

        boolean added = playlistService.addTrackToPlaylist(playlistIdx, tracks.get(trackIdx));
        if (added) {
            printSuccess("Added '" + tracks.get(trackIdx).getTitle() + "' to '" + playlists.get(playlistIdx).getName()
                    + "'!");
        } else {
            printError("Track already exists in this playlist.");
        }
    }

    private void removeTrackFromPlaylist() {
        List<Playlist> playlists = playlistService.getAllPlaylists();
        if (playlists.isEmpty()) {
            printError("No playlists found.");
            return;
        }

        System.out.println(YELLOW + "  Select playlist:" + RESET);
        for (int i = 0; i < playlists.size(); i++) {
            System.out.printf("  %s%d.%s %s (%d tracks)%n", GREEN, i + 1, RESET,
                    playlists.get(i).getName(), playlists.get(i).getTrackCount());
        }
        int playlistIdx = readInt("  Playlist number: ") - 1;
        if (playlistIdx < 0 || playlistIdx >= playlists.size()) {
            printError("Invalid playlist selection.");
            return;
        }

        Playlist playlist = playlists.get(playlistIdx);
        if (playlist.getTracks().isEmpty()) {
            printError("Playlist is empty.");
            return;
        }
        printTrackList(playlist.getTracks());
        int trackIdx = readInt("  Track number to remove: ") - 1;

        boolean removed = playlistService.removeTrackFromPlaylist(playlistIdx, trackIdx);
        if (removed) {
            printSuccess("Track removed from playlist.");
        } else {
            printError("Failed to remove track.");
        }
    }

    private void renamePlaylist() {
        List<Playlist> playlists = playlistService.getAllPlaylists();
        if (playlists.isEmpty()) {
            printError("No playlists found.");
            return;
        }
        for (int i = 0; i < playlists.size(); i++) {
            System.out.printf("  %s%d.%s %s%n", GREEN, i + 1, RESET, playlists.get(i).getName());
        }
        int idx = readInt("  Playlist number to rename: ") - 1;
        String newName = readString("  Enter new name: ");
        boolean renamed = playlistService.renamePlaylist(idx, newName);
        if (renamed) {
            printSuccess("Playlist renamed to '" + newName + "'!");
        } else {
            printError("Failed to rename playlist.");
        }
    }

    private void deletePlaylist() {
        List<Playlist> playlists = playlistService.getAllPlaylists();
        if (playlists.isEmpty()) {
            printError("No playlists found.");
            return;
        }
        for (int i = 0; i < playlists.size(); i++) {
            System.out.printf("  %s%d.%s %s%n", GREEN, i + 1, RESET, playlists.get(i).getName());
        }
        int idx = readInt("  Playlist number to delete: ") - 1;
        String name = (idx >= 0 && idx < playlists.size()) ? playlists.get(idx).getName() : "";
        boolean deleted = playlistService.deletePlaylist(idx);
        if (deleted) {
            printSuccess("Playlist '" + name + "' deleted.");
        } else {
            printError("Failed to delete playlist.");
        }
    }

    private void playPlaylist() {
        List<Playlist> playlists = playlistService.getAllPlaylists();
        if (playlists.isEmpty()) {
            printError("No playlists found.");
            return;
        }
        for (int i = 0; i < playlists.size(); i++) {
            System.out.printf("  %s%d.%s %s (%d tracks)%n", GREEN, i + 1, RESET,
                    playlists.get(i).getName(), playlists.get(i).getTrackCount());
        }
        int idx = readInt("  Playlist number to play: ") - 1;
        if (idx < 0 || idx >= playlists.size()) {
            printError("Invalid selection.");
            return;
        }
        Playlist playlist = playlists.get(idx);
        if (playlist.getTracks().isEmpty()) {
            printError("Playlist is empty.");
            return;
        }
        // Play first track, queue the rest
        List<Track> tracks = playlist.getTracks();
        player.clearQueue();
        player.play(tracks.get(0));
        for (int i = 1; i < tracks.size(); i++) {
            player.addToQueue(tracks.get(i));
        }
        printSuccess("Now playing playlist '" + playlist.getName() + "' (" + tracks.size() + " tracks queued)");
        player.simulatePlayback();
    }

    // =====================================================================
    // 3. ARTISTS & ALBUMS MENU
    // =====================================================================

    private void artistAlbumMenu() {
        boolean running = true;
        while (running) {
            System.out.println();
            printSectionHeader("ARTISTS & ALBUMS");
            System.out.println(
                    CYAN + "  │  " + GREEN + "1." + RESET + " Browse All Artists              " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + GREEN + "2." + RESET + " Search Artists                  " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + GREEN + "3." + RESET + " Browse All Albums               " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + RED + "0." + RESET + " Back to Main Menu              " + CYAN + "│" + RESET);
            printMenuBottom();

            int choice = readInt("  Enter your choice: ");
            switch (choice) {
                case 1:
                    browseArtists();
                    break;
                case 2:
                    searchArtists();
                    break;
                case 3:
                    browseAlbums();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    printError("Invalid choice.");
            }
        }
    }

    private void browseArtists() {
        List<Artist> artists = artistService.getAllArtists();
        System.out.println();
        printSectionHeader("ALL ARTISTS (" + artists.size() + ")");
        for (int i = 0; i < artists.size(); i++) {
            Artist a = artists.get(i);
            System.out.printf("  %s%2d.%s %-25s %-15s %s listeners%n", GREEN, i + 1, RESET,
                    a.getName(), a.getGenre(), a.getFormattedListeners());
        }
        printMenuBottom();

        int idx = readInt("  Select artist for details (0 to go back): ") - 1;
        if (idx >= 0 && idx < artists.size()) {
            artistService.printArtistDetails(artists.get(idx));
            // Option to view album tracks
            Artist artist = artists.get(idx);
            if (!artist.getAlbums().isEmpty()) {
                int albumIdx = readInt("  Select album to view tracks (0 to go back): ") - 1;
                if (albumIdx >= 0 && albumIdx < artist.getAlbums().size()) {
                    Album album = artist.getAlbums().get(albumIdx);
                    viewAlbumDetails(album);
                }
            }
        }
    }

    private void searchArtists() {
        String query = readString("  Search artist: ");
        List<Artist> results = artistService.searchArtists(query);
        if (results.isEmpty()) {
            printInfo("No artists found matching '" + query + "'.");
            return;
        }
        System.out.println();
        printSectionHeader("SEARCH RESULTS (" + results.size() + ")");
        for (int i = 0; i < results.size(); i++) {
            Artist a = results.get(i);
            System.out.printf("  %s%d.%s %-25s %-15s %s listeners%n", GREEN, i + 1, RESET,
                    a.getName(), a.getGenre(), a.getFormattedListeners());
        }
        printMenuBottom();

        int idx = readInt("  Select artist for details (0 to go back): ") - 1;
        if (idx >= 0 && idx < results.size()) {
            artistService.printArtistDetails(results.get(idx));
        }
    }

    private void browseAlbums() {
        List<Album> albums = library.getAllAlbums();
        System.out.println();
        printSectionHeader("ALL ALBUMS (" + albums.size() + ")");
        for (int i = 0; i < albums.size(); i++) {
            Album a = albums.get(i);
            System.out.printf("  %s%2d.%s %-30s %-20s (%d)  %d tracks%n",
                    GREEN, i + 1, RESET, a.getTitle(), a.getArtistName(), a.getReleaseYear(), a.getTracks().size());
        }
        printMenuBottom();

        int idx = readInt("  Select album for details (0 to go back): ") - 1;
        if (idx >= 0 && idx < albums.size()) {
            viewAlbumDetails(albums.get(idx));
        }
    }

    private void viewAlbumDetails(Album album) {
        System.out.println();
        System.out.println(BOLD + GREEN + "  ╔═══════════════════════════════════════════╗" + RESET);
        System.out.printf(BOLD + GREEN + "  ║  💿 %-38s ║%n" + RESET, album.getTitle());
        System.out.println(BOLD + GREEN + "  ╚═══════════════════════════════════════════╝" + RESET);
        System.out.println(CYAN + "    Artist:   " + RESET + album.getArtistName());
        System.out.println(CYAN + "    Year:     " + RESET + album.getReleaseYear());
        System.out.println(CYAN + "    Tracks:   " + RESET + album.getTracks().size());
        System.out.println(CYAN + "    Duration: " + RESET + album.getFormattedTotalDuration());
        System.out.println();
        printTrackList(album.getTracks());

        System.out.println(YELLOW + "  Enter track number to play, 'a' to play entire album, or 0 to go back:" + RESET);
        String input = readString("  > ");
        if (input.equalsIgnoreCase("a")) {
            List<Track> tracks = album.getTracks();
            player.clearQueue();
            player.play(tracks.get(0));
            for (int i = 1; i < tracks.size(); i++) {
                player.addToQueue(tracks.get(i));
            }
            printSuccess("Playing album '" + album.getTitle() + "' (" + tracks.size() + " tracks queued)");
            player.simulatePlayback();
        } else {
            try {
                int idx = Integer.parseInt(input) - 1;
                if (idx == -1)
                    return;
                if (idx >= 0 && idx < album.getTracks().size()) {
                    player.play(album.getTracks().get(idx));
                    player.simulatePlayback();
                }
            } catch (NumberFormatException e) {
                // just go back
            }
        }
    }

    // =====================================================================
    // 4. SUBSCRIPTION MENU
    // =====================================================================

    private void subscriptionMenu() {
        boolean running = true;
        while (running) {
            System.out.println();
            printSectionHeader("SUBSCRIPTION");
            System.out.println(
                    CYAN + "  │  " + GREEN + "1." + RESET + " View Plans                      " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + GREEN + "2." + RESET + " Purchase / Upgrade Plan         " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + GREEN + "3." + RESET + " Cancel Subscription             " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + GREEN + "4." + RESET + " Current Plan Details            " + CYAN + "│" + RESET);
            System.out.println(
                    CYAN + "  │  " + RED + "0." + RESET + " Back to Main Menu              " + CYAN + "│" + RESET);
            printMenuBottom();

            int choice = readInt("  Enter your choice: ");
            switch (choice) {
                case 1:
                    subscriptionService.printPlanComparison();
                    break;
                case 2:
                    purchasePlan();
                    break;
                case 3:
                    cancelSubscription();
                    break;
                case 4:
                    showCurrentPlan();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    printError("Invalid choice.");
            }
        }
    }

    private void purchasePlan() {
        subscriptionService.printPlanComparison();
        Subscription[] plans = subscriptionService.getAvailablePlans();
        System.out.println(YELLOW + "  Select plan to purchase:" + RESET);
        for (int i = 0; i < plans.length; i++) {
            System.out.printf("  %s%d.%s %s - %s%n", GREEN, i + 1, RESET,
                    plans[i].getDisplayName(), plans[i].getFormattedPrice());
        }
        int idx = readInt("  Plan number (0 to cancel): ") - 1;
        if (idx < 0 || idx >= plans.length)
            return;

        Subscription selected = plans[idx];
        System.out.printf(YELLOW + "  Confirm purchase of %s plan at %s? (y/n): " + RESET,
                selected.getDisplayName(), selected.getFormattedPrice());
        String confirm = readString("").toLowerCase();
        if (confirm.equals("y") || confirm.equals("yes")) {
            boolean success = subscriptionService.purchasePlan(selected);
            if (success) {
                printSuccess("🎉 Successfully subscribed to " + selected.getDisplayName() + " plan!");
                if (selected.isAdFree())
                    printSuccess("✓ Ad-free experience enabled.");
                if (selected.hasOfflineMode())
                    printSuccess("✓ Offline mode unlocked.");
                if (selected.hasUnlimitedSkips())
                    printSuccess("✓ Unlimited skips activated.");
            } else {
                printInfo("You are already on the " + selected.getDisplayName() + " plan.");
            }
        } else {
            printInfo("Purchase cancelled.");
        }
    }

    private void cancelSubscription() {
        boolean cancelled = subscriptionService.cancelSubscription();
        if (cancelled) {
            printSuccess("Subscription cancelled. You are now on the Free plan.");
        } else {
            printInfo("You are already on the Free plan.");
        }
    }

    private void showCurrentPlan() {
        Subscription plan = subscriptionService.getCurrentPlan();
        System.out.println();
        System.out.println(BOLD + GREEN + "  ╔═══════════════════════════════════════════╗" + RESET);
        System.out.println(BOLD + GREEN + "  ║        CURRENT PLAN DETAILS               ║" + RESET);
        System.out.println(BOLD + GREEN + "  ╚═══════════════════════════════════════════╝" + RESET);
        System.out.println(CYAN + "    Plan:      " + BOLD + GREEN + plan.getDisplayName() + RESET);
        System.out.println(CYAN + "    Price:     " + RESET + plan.getFormattedPrice());
        System.out.println(CYAN + "    Skips:     " + RESET
                + (plan.hasUnlimitedSkips() ? "Unlimited" : plan.getMaxSkipsPerHour() + "/hour"));
        System.out.println(CYAN + "    Offline:   " + RESET
                + (plan.hasOfflineMode() ? GREEN + "✓ Enabled" : RED + "✗ Disabled") + RESET);
        System.out.println(CYAN + "    Ad-Free:   " + RESET
                + (plan.isAdFree() ? GREEN + "✓ Enabled" : RED + "✗ Disabled") + RESET);
        System.out.println(CYAN + "    Info:      " + RESET + plan.getDescription());
        System.out.println();
    }

    // =====================================================================
    // 5. PROFILE MENU
    // =====================================================================

    private void profileMenu() {
        System.out.println();
        System.out.println(BOLD + GREEN + "  ╔═══════════════════════════════════════════╗" + RESET);
        System.out.println(BOLD + GREEN + "  ║            👤  MY PROFILE                 ║" + RESET);
        System.out.println(BOLD + GREEN + "  ╚═══════════════════════════════════════════╝" + RESET);
        System.out.println(CYAN + "    Username:      " + BOLD + WHITE + user.getUsername() + RESET);
        System.out.println(CYAN + "    Email:         " + RESET + user.getEmail());
        System.out.println(CYAN + "    Plan:          " + GREEN + user.getSubscription().getDisplayName() + RESET);
        System.out.println(CYAN + "    Playlists:     " + RESET + user.getPlaylists().size());
        System.out.println(CYAN + "    Liked Tracks:  " + RESET + user.getLikedTracks().size());

        int skips = user.getSkipsRemaining();
        String skipsStr = (skips == -1) ? "Unlimited" : String.valueOf(skips);
        System.out.println(CYAN + "    Skips Left:    " + RESET + skipsStr);
        System.out.println();

        if (!user.getLikedTracks().isEmpty()) {
            System.out.println(BOLD + YELLOW + "    ♥ Liked Tracks:" + RESET);
            System.out.println(CYAN + "    ─────────────────────────────────────────" + RESET);
            for (int i = 0; i < user.getLikedTracks().size(); i++) {
                Track t = user.getLikedTracks().get(i);
                System.out.printf("    %d. %-30s %-20s %s%n", i + 1, t.getTitle(), t.getArtistName(),
                        t.getFormattedDuration());
            }
            System.out.println();
        }
        readString("  Press Enter to go back...");
    }

    // =====================================================================
    // 6. SEARCH MENU
    // =====================================================================

    private void searchMenu() {
        String query = readString("  🔍 Search tracks, artists, albums: ");
        if (query.isEmpty())
            return;

        // Search tracks (uses Searchable interface — polymorphism)
        List<Track> trackResults = library.search(query);
        List<Artist> artistResults = artistService.searchArtists(query);

        System.out.println();
        if (trackResults.isEmpty() && artistResults.isEmpty()) {
            printInfo("No results found for '" + query + "'.");
            return;
        }

        if (!artistResults.isEmpty()) {
            printSectionHeader("MATCHING ARTISTS (" + artistResults.size() + ")");
            for (int i = 0; i < artistResults.size(); i++) {
                Artist a = artistResults.get(i);
                System.out.printf("  %s%d.%s %-25s %-15s %s listeners%n",
                        GREEN, i + 1, RESET, a.getName(), a.getGenre(), a.getFormattedListeners());
            }
            System.out.println();
        }

        if (!trackResults.isEmpty()) {
            printSectionHeader("MATCHING TRACKS (" + trackResults.size() + ")");
            printTrackList(trackResults);

            int trackChoice = readInt("  Enter track number to play (0 to go back): ") - 1;
            if (trackChoice >= 0 && trackChoice < trackResults.size()) {
                player.play(trackResults.get(trackChoice));
                player.simulatePlayback();
            }
        }
    }

    // =====================================================================
    // UTILITY / HELPER METHODS
    // =====================================================================

    private void printSectionHeader(String title) {
        System.out.println(BOLD + CYAN + "  ┌─────────────────────────────────────┐" + RESET);
        System.out.printf(BOLD + CYAN + "  │  %-35s│%n" + RESET, title);
        System.out.println(BOLD + CYAN + "  ├─────────────────────────────────────┤" + RESET);
    }

    private void printMenuBottom() {
        System.out.println(BOLD + CYAN + "  └─────────────────────────────────────┘" + RESET);
    }

    private void printTrackList(List<Track> tracks) {
        System.out.printf("  %s%-4s %-35s %-25s %-20s %s%s%n", BOLD + CYAN,
                "#", "TITLE", "ARTIST", "ALBUM", "TIME", RESET);
        System.out.println(CYAN + "  " + "─".repeat(90) + RESET);
        for (int i = 0; i < tracks.size(); i++) {
            Track t = tracks.get(i);
            String likeIcon = t.isLiked() ? " ♥" : "";
            System.out.printf("  %s%-4d%s %-35s %-25s %-20s %s%s%n",
                    GREEN, i + 1, RESET,
                    truncate(t.getTitle(), 33),
                    truncate(t.getArtistName(), 23),
                    truncate(t.getAlbumTitle(), 18),
                    t.getFormattedDuration(),
                    RED + likeIcon + RESET);
        }
    }

    private String truncate(String str, int maxLen) {
        if (str.length() <= maxLen)
            return str;
        return str.substring(0, maxLen - 2) + "..";
    }

    private void printSuccess(String message) {
        System.out.println(GREEN + "  ✓ " + message + RESET);
    }

    private void printError(String message) {
        System.out.println(RED + "  ✗ " + message + RESET);
    }

    private void printInfo(String message) {
        System.out.println(YELLOW + "  ℹ " + message + RESET);
    }

    private void printGoodbye() {
        System.out.println();
        System.out.println(BOLD + GREEN + "  ╔═══════════════════════════════════════════╗" + RESET);
        System.out.println(BOLD + GREEN + "  ║   Thanks for using Spotify! Goodbye! ♫    ║" + RESET);
        System.out.println(BOLD + GREEN + "  ╚═══════════════════════════════════════════╝" + RESET);
        System.out.println();
    }

    private int readInt(String prompt) {
        System.out.print(YELLOW + prompt + RESET);
        try {
            String line = scanner.nextLine().trim();
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private String readString(String prompt) {
        System.out.print(YELLOW + prompt + RESET);
        return scanner.nextLine().trim();
    }
}
