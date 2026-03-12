package com.spotify.service;

import com.spotify.model.*;
import java.util.*;

/**
 * Central music library — stores and provides all artists, albums, and tracks.
 * Seeds sample data on construction.
 * Implements Searchable (Polymorphism — MusicLibrary IS-A Searchable).
 */
public class MusicLibrary implements Searchable {

    private final List<Artist> artists;
    private final List<Album> albums;
    private final List<Track> tracks;

    public MusicLibrary() {
        this.artists = new ArrayList<>();
        this.albums = new ArrayList<>();
        this.tracks = new ArrayList<>();
        seedData();
    }

    // --- Getters ---
    public List<Artist> getAllArtists() {
        return Collections.unmodifiableList(artists);
    }

    public List<Album> getAllAlbums() {
        return Collections.unmodifiableList(albums);
    }

    public List<Track> getAllTracks() {
        return Collections.unmodifiableList(tracks);
    }

    // --- Search (implements Searchable interface — Polymorphism) ---
    @Override
    public List<Track> search(String query) {
        String lowerQuery = query.toLowerCase();
        List<Track> results = new ArrayList<>();
        for (Track t : tracks) {
            if (t.getTitle().toLowerCase().contains(lowerQuery) ||
                    t.getArtistName().toLowerCase().contains(lowerQuery) ||
                    t.getAlbumTitle().toLowerCase().contains(lowerQuery) ||
                    t.getGenre().toLowerCase().contains(lowerQuery)) {
                results.add(t);
            }
        }
        return results;
    }

    /**
     * Find an artist by name (case-insensitive partial match).
     */
    public List<Artist> searchArtists(String query) {
        String lowerQuery = query.toLowerCase();
        List<Artist> results = new ArrayList<>();
        for (Artist a : artists) {
            if (a.getName().toLowerCase().contains(lowerQuery) ||
                    a.getGenre().toLowerCase().contains(lowerQuery)) {
                results.add(a);
            }
        }
        return results;
    }

    /**
     * Get tracks by genre.
     */
    public List<Track> getTracksByGenre(String genre) {
        List<Track> results = new ArrayList<>();
        for (Track t : tracks) {
            if (t.getGenre().equalsIgnoreCase(genre)) {
                results.add(t);
            }
        }
        return results;
    }

    /**
     * Get all unique genres in the library.
     */
    public List<String> getAllGenres() {
        Set<String> genres = new LinkedHashSet<>();
        for (Track t : tracks) {
            genres.add(t.getGenre());
        }
        return new ArrayList<>(genres);
    }

    // =====================================================================
    // SAMPLE DATA SEEDING
    // =====================================================================
    private void seedData() {
        // --- Artists ---
        Artist arijit = new Artist("A01", "Arijit Singh", "Bollywood", 75_000_000);
        Artist taylor = new Artist("A02", "Taylor Swift", "Pop", 90_000_000);
        Artist eminem = new Artist("A03", "Eminem", "Hip-Hop", 65_000_000);
        Artist arRahman = new Artist("A04", "A.R. Rahman", "Bollywood", 45_000_000);
        Artist weeknd = new Artist("A05", "The Weeknd", "R&B", 85_000_000);
        Artist coldplay = new Artist("A06", "Coldplay", "Rock", 70_000_000);
        Artist doja = new Artist("A07", "Doja Cat", "Pop/Rap", 55_000_000);
        Artist pritam = new Artist("A08", "Pritam", "Bollywood", 40_000_000);
        Artist drake = new Artist("A09", "Drake", "Hip-Hop", 80_000_000);
        Artist adele = new Artist("A10", "Adele", "Pop/Soul", 60_000_000);
        Artist ed = new Artist("A11", "Ed Sheeran", "Pop", 82_000_000);
        Artist billie = new Artist("A12", "Billie Eilish", "Alternative", 72_000_000);

        // --- Albums & Tracks ---

        // Arijit Singh
        Album aashiqui2 = createAlbum("AL01", "Aashiqui 2", "Arijit Singh", 2013, arijit, new String[][] {
                { "T01", "Tum Hi Ho", "240", "Bollywood" },
                { "T02", "Sunn Raha Hai", "295", "Bollywood" },
                { "T03", "Chahun Main Ya Naa", "275", "Bollywood" },
                { "T04", "Hum Mar Jayenge", "210", "Bollywood" },
                { "T05", "Milne Hai Mujhse Aayi", "250", "Bollywood" },
        });

        Album aeForLove = createAlbum("AL02", "Ae Dil Hai Mushkil", "Arijit Singh", 2016, arijit, new String[][] {
                { "T06", "Ae Dil Hai Mushkil", "268", "Bollywood" },
                { "T07", "Channa Mereya", "289", "Bollywood" },
                { "T08", "Bulleya", "245", "Bollywood" },
        });

        // Taylor Swift
        Album midnights = createAlbum("AL03", "Midnights", "Taylor Swift", 2022, taylor, new String[][] {
                { "T09", "Anti-Hero", "200", "Pop" },
                { "T10", "Lavender Haze", "202", "Pop" },
                { "T11", "Midnight Rain", "174", "Pop" },
                { "T12", "Bejeweled", "194", "Pop" },
                { "T13", "Karma", "204", "Pop" },
        });

        Album folklore = createAlbum("AL04", "Folklore", "Taylor Swift", 2020, taylor, new String[][] {
                { "T14", "Cardigan", "239", "Indie Folk" },
                { "T15", "Exile", "248", "Indie Folk" },
                { "T16", "August", "261", "Indie Folk" },
                { "T17", "Betty", "294", "Indie Folk" },
        });

        // Eminem
        Album curtainCall = createAlbum("AL05", "Curtain Call", "Eminem", 2005, eminem, new String[][] {
                { "T18", "Lose Yourself", "326", "Hip-Hop" },
                { "T19", "Without Me", "290", "Hip-Hop" },
                { "T20", "Stan", "404", "Hip-Hop" },
                { "T21", "The Real Slim Shady", "284", "Hip-Hop" },
                { "T22", "Mockingbird", "250", "Hip-Hop" },
        });

        // A.R. Rahman
        Album roja = createAlbum("AL06", "Roja", "A.R. Rahman", 1992, arRahman, new String[][] {
                { "T23", "Roja Janeman", "320", "Bollywood" },
                { "T24", "Chinna Chinna Aasai", "298", "Bollywood" },
                { "T25", "Pudhu Vellai Mazhai", "265", "Bollywood" },
        });

        Album slumdog = createAlbum("AL07", "Slumdog Millionaire", "A.R. Rahman", 2008, arRahman, new String[][] {
                { "T26", "Jai Ho", "312", "Bollywood" },
                { "T27", "O Saya", "228", "Bollywood" },
                { "T28", "Latika's Theme", "195", "Bollywood" },
        });

        // The Weeknd
        Album afterHours = createAlbum("AL08", "After Hours", "The Weeknd", 2020, weeknd, new String[][] {
                { "T29", "Blinding Lights", "200", "R&B" },
                { "T30", "Save Your Tears", "215", "R&B" },
                { "T31", "In Your Eyes", "236", "R&B" },
                { "T32", "Heartless", "198", "R&B" },
        });

        Album starboy = createAlbum("AL09", "Starboy", "The Weeknd", 2016, weeknd, new String[][] {
                { "T33", "Starboy", "230", "R&B" },
                { "T34", "I Feel It Coming", "269", "R&B" },
                { "T35", "Die For You", "260", "R&B" },
        });

        // Coldplay
        Album parachutes = createAlbum("AL10", "Parachutes", "Coldplay", 2000, coldplay, new String[][] {
                { "T36", "Yellow", "269", "Rock" },
                { "T37", "Shiver", "300", "Rock" },
                { "T38", "Trouble", "270", "Rock" },
        });

        Album vivaLaVida = createAlbum("AL11", "Viva la Vida", "Coldplay", 2008, coldplay, new String[][] {
                { "T39", "Viva la Vida", "242", "Rock" },
                { "T40", "Violet Hill", "222", "Rock" },
                { "T41", "Lovers in Japan", "234", "Rock" },
        });

        // Doja Cat
        Album planetHer = createAlbum("AL12", "Planet Her", "Doja Cat", 2021, doja, new String[][] {
                { "T42", "Kiss Me More", "209", "Pop/Rap" },
                { "T43", "Need to Know", "211", "Pop/Rap" },
                { "T44", "Woman", "173", "Pop/Rap" },
        });

        // Pritam
        Album yjhd = createAlbum("AL13", "Yeh Jawaani Hai Deewani", "Pritam", 2013, pritam, new String[][] {
                { "T45", "Badtameez Dil", "234", "Bollywood" },
                { "T46", "Balam Pichkari", "264", "Bollywood" },
                { "T47", "Kabira", "230", "Bollywood" },
                { "T48", "Dilliwaali Girlfriend", "224", "Bollywood" },
        });

        Album jab = createAlbum("AL14", "Jab We Met", "Pritam", 2007, pritam, new String[][] {
                { "T49", "Tum Se Hi", "314", "Bollywood" },
                { "T50", "Nagada Nagada", "242", "Bollywood" },
                { "T51", "Mauja Hi Mauja", "252", "Bollywood" },
        });

        // Drake
        Album views = createAlbum("AL15", "Views", "Drake", 2016, drake, new String[][] {
                { "T52", "Hotline Bling", "267", "Hip-Hop" },
                { "T53", "One Dance", "173", "Hip-Hop" },
                { "T54", "Controlla", "245", "Hip-Hop" },
                { "T55", "Too Good", "262", "Hip-Hop" },
        });

        // Adele
        Album album21 = createAlbum("AL16", "21", "Adele", 2011, adele, new String[][] {
                { "T56", "Rolling in the Deep", "228", "Pop/Soul" },
                { "T57", "Someone Like You", "285", "Pop/Soul" },
                { "T58", "Set Fire to the Rain", "242", "Pop/Soul" },
                { "T59", "Rumour Has It", "224", "Pop/Soul" },
        });

        Album album30 = createAlbum("AL17", "30", "Adele", 2021, adele, new String[][] {
                { "T60", "Easy On Me", "224", "Pop/Soul" },
                { "T61", "Oh My God", "234", "Pop/Soul" },
                { "T62", "I Drink Wine", "371", "Pop/Soul" },
        });

        // Ed Sheeran
        Album divide = createAlbum("AL18", "÷ (Divide)", "Ed Sheeran", 2017, ed, new String[][] {
                { "T63", "Shape of You", "233", "Pop" },
                { "T64", "Perfect", "263", "Pop" },
                { "T65", "Castle on the Hill", "261", "Pop" },
                { "T66", "Galway Girl", "170", "Pop" },
        });

        // Billie Eilish
        Album happier = createAlbum("AL19", "Happier Than Ever", "Billie Eilish", 2021, billie, new String[][] {
                { "T67", "Happier Than Ever", "298", "Alternative" },
                { "T68", "Therefore I Am", "174", "Alternative" },
                { "T69", "My Future", "210", "Alternative" },
                { "T70", "NDA", "190", "Alternative" },
        });

        // Add all artists
        Collections.addAll(artists, arijit, taylor, eminem, arRahman, weeknd, coldplay,
                doja, pritam, drake, adele, ed, billie);
    }

    /**
     * Helper to create an album with tracks and register everything in the library.
     */
    private Album createAlbum(String albumId, String title, String artistName, int year,
            Artist artist, String[][] trackData) {
        Album album = new Album(albumId, title, artistName, year);
        for (String[] td : trackData) {
            Track track = new Track(td[0], td[1], artistName, title, Integer.parseInt(td[2]), td[3]);
            album.addTrack(track);
            this.tracks.add(track);
        }
        artist.addAlbum(album);
        this.albums.add(album);
        return album;
    }
}
