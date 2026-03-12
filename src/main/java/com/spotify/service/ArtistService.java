package com.spotify.service;

import com.spotify.model.Album;
import com.spotify.model.Artist;
import java.util.List;

/**
 * Service to browse artists and albums.
 * Demonstrates delegation — relies on MusicLibrary for data.
 */
public class ArtistService {

    private final MusicLibrary library;

    public ArtistService(MusicLibrary library) {
        this.library = library;
    }

    /**
     * Returns all artists in the library.
     */
    public List<Artist> getAllArtists() {
        return library.getAllArtists();
    }

    /**
     * Returns all albums in the library.
     */
    public List<Album> getAllAlbums() {
        return library.getAllAlbums();
    }

    /**
     * Search artists by name or genre.
     */
    public List<Artist> searchArtists(String query) {
        return library.searchArtists(query);
    }

    /**
     * Get a specific artist by index (0-based).
     */
    public Artist getArtist(int index) {
        List<Artist> artists = library.getAllArtists();
        if (index < 0 || index >= artists.size())
            return null;
        return artists.get(index);
    }

    /**
     * Get albums by a specific artist.
     */
    public List<Album> getAlbumsByArtist(Artist artist) {
        return artist.getAlbums();
    }

    /**
     * Print detailed artist info.
     */
    public void printArtistDetails(Artist artist) {
        String CYAN = "\u001B[36m";
        String GREEN = "\u001B[32m";
        String YELLOW = "\u001B[33m";
        String BOLD = "\u001B[1m";
        String RESET = "\u001B[0m";

        System.out.println();
        System.out.println(BOLD + GREEN + "  ╔═══════════════════════════════════════════╗" + RESET);
        System.out.printf(BOLD + GREEN + "  ║  🎤 %-38s ║%n" + RESET, artist.getName());
        System.out.println(BOLD + GREEN + "  ╚═══════════════════════════════════════════╝" + RESET);
        System.out.println(CYAN + "    Genre:             " + RESET + artist.getGenre());
        System.out.println(CYAN + "    Monthly Listeners: " + RESET + artist.getFormattedListeners());
        System.out.println(CYAN + "    Albums:            " + RESET + artist.getAlbums().size());
        System.out.println();

        if (!artist.getAlbums().isEmpty()) {
            System.out.println(BOLD + YELLOW + "    Albums:" + RESET);
            System.out.println(CYAN + "    ─────────────────────────────────────────" + RESET);
            int idx = 1;
            for (Album album : artist.getAlbums()) {
                System.out.printf("    %d. %-30s (%d) - %d tracks%n",
                        idx++, album.getTitle(), album.getReleaseYear(), album.getTracks().size());
            }
        }
        System.out.println();
    }
}
