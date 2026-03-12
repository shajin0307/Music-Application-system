package com.spotify.ui;

import com.spotify.model.*;
import com.spotify.service.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.Queue;

import static com.spotify.ui.SpotifyTheme.*;

/**
 * Modern Spotify-inspired Swing GUI.
 */
public class SwingUI extends JFrame {

    private final User user;
    private final MusicLibrary library;
    private final MusicPlayerService player;
    private final PlaylistService playlistService;
    private final SubscriptionService subscriptionService;
    private final ArtistService artistService;

    // UI panels
    private JPanel contentPanel;
    private JPanel sidebarPanel;
    private JPanel playerPanel;
    private CardLayout contentLayout;
    private JLabel nowPlayingTitle;
    private JLabel nowPlayingArtist;
    private JLabel nowPlayingAlbum;
    private JButton playPauseBtn;
    private JPanel queueListPanel;
    private JProgressBar progressBar;
    private Timer playbackTimer;
    private int playbackProgress;

    public SwingUI() {
        this.user = new User("U01", "MusicLover", "user@spotify.com");
        this.library = new MusicLibrary();
        this.player = new MusicPlayerService(user);
        this.playlistService = new PlaylistService(user);
        this.subscriptionService = new SubscriptionService(user);
        this.artistService = new ArtistService(library);

        initUI();
    }

    private void initUI() {
        setTitle("Spotify Music System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1200, 750);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_DARK);
        setLayout(new BorderLayout(0, 0));

        // Sidebar
        sidebarPanel = createSidebar();
        add(sidebarPanel, BorderLayout.WEST);

        // Main content area with CardLayout
        contentLayout = new CardLayout();
        contentPanel = new JPanel(contentLayout);
        contentPanel.setBackground(BG_DARK);
        add(contentPanel, BorderLayout.CENTER);

        // Add content pages
        contentPanel.add(createHomePage(), "HOME");
        contentPanel.add(createArtistsPage(), "ARTISTS");
        contentPanel.add(createAlbumsPage(), "ALBUMS");
        contentPanel.add(createPlaylistsPage(), "PLAYLISTS");
        contentPanel.add(createSearchPage(), "SEARCH");
        contentPanel.add(createSubscriptionPage(), "SUBSCRIPTION");
        contentPanel.add(createProfilePage(), "PROFILE");
        contentPanel.add(createLikedPage(), "LIKED");

        // Bottom player bar
        playerPanel = createPlayerBar();
        add(playerPanel, BorderLayout.SOUTH);

        contentLayout.show(contentPanel, "HOME");
    }

    // ===== SIDEBAR =====
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(BG_SIDEBAR);
        sidebar.setPreferredSize(new Dimension(200, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(16, 12, 16, 12));

        // Logo
        JLabel logo = createLabel("\u266B  Spotify", FONT_HEADING, GREEN);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(30));

        // Nav items
        String[][] navItems = {
                { ">>", " Home", "HOME" },
                { "#", " Browse Artists", "ARTISTS" },
                { "*", " Albums", "ALBUMS" },
                { "+", " Playlists", "PLAYLISTS" },
                { "<3", " Liked Songs", "LIKED" },
                { "?", " Search", "SEARCH" },
        };

        for (String[] item : navItems) {
            JButton navBtn = new JButton(item[0] + item[1]);
            navBtn.setFont(FONT_BODY);
            navBtn.setForeground(TEXT_SECONDARY);
            navBtn.setBackground(BG_SIDEBAR);
            navBtn.setBorderPainted(false);
            navBtn.setFocusPainted(false);
            navBtn.setHorizontalAlignment(SwingConstants.LEFT);
            navBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            navBtn.setMaximumSize(new Dimension(200, 36));
            navBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
            navBtn.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
            navBtn.setOpaque(true);
            String page = item[2];
            navBtn.addActionListener(e -> {
                if (page.equals("PLAYLISTS")) {
                    contentPanel.add(createPlaylistsPage(), "PLAYLISTS");
                } else if (page.equals("LIKED")) {
                    contentPanel.add(createLikedPage(), "LIKED");
                } else if (page.equals("PROFILE")) {
                    contentPanel.add(createProfilePage(), "PROFILE");
                }
                contentLayout.show(contentPanel, page);
            });
            navBtn.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    navBtn.setForeground(TEXT_PRIMARY);
                    navBtn.setBackground(BG_HOVER);
                }

                public void mouseExited(MouseEvent e) {
                    navBtn.setForeground(TEXT_SECONDARY);
                    navBtn.setBackground(BG_SIDEBAR);
                }
            });
            sidebar.add(navBtn);
            sidebar.add(Box.createVerticalStrut(2));
        }

        sidebar.add(Box.createVerticalGlue());

        // Bottom section: subscription + profile
        JButton subBtn = new JButton("$ Subscription");
        styleNavButton(subBtn, BG_SIDEBAR);
        subBtn.addActionListener(e -> {
            contentPanel.add(createSubscriptionPage(), "SUBSCRIPTION");
            contentLayout.show(contentPanel, "SUBSCRIPTION");
        });
        sidebar.add(subBtn);
        sidebar.add(Box.createVerticalStrut(4));

        JButton profileBtn = new JButton("@ " + user.getUsername());
        styleNavButton(profileBtn, BG_SIDEBAR);
        profileBtn.setForeground(GREEN);
        profileBtn.addActionListener(e -> {
            contentPanel.add(createProfilePage(), "PROFILE");
            contentLayout.show(contentPanel, "PROFILE");
        });
        sidebar.add(profileBtn);

        return sidebar;
    }

    private void styleNavButton(JButton btn, Color bg) {
        btn.setFont(FONT_BODY);
        btn.setForeground(TEXT_SECONDARY);
        btn.setBackground(bg);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(200, 36));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
        btn.setOpaque(true);
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setForeground(TEXT_PRIMARY);
                btn.setBackground(BG_HOVER);
            }

            public void mouseExited(MouseEvent e) {
                btn.setForeground(TEXT_SECONDARY);
                btn.setBackground(bg);
            }
        });
    }

    // ===== HOME PAGE =====
    private JPanel createHomePage() {
        JPanel page = new JPanel(new BorderLayout(0, 0));
        page.setBackground(BG_DARK);
        page.setBorder(BorderFactory.createEmptyBorder(20, 24, 10, 24));

        JLabel title = createLabel("Good vibes \u266B", FONT_TITLE, TEXT_PRIMARY);
        JLabel subtitle = createLabel("All Tracks \u2014 " + library.getAllTracks().size() + " songs", FONT_BODY,
                TEXT_SECONDARY);
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_DARK);
        header.add(title, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));
        page.add(header, BorderLayout.NORTH);

        page.add(createTrackListPanel(library.getAllTracks()), BorderLayout.CENTER);
        return page;
    }

    // ===== TRACK LIST PANEL (reusable) =====
    private JScrollPane createTrackListPanel(List<Track> tracks) {
        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(BG_DARK);

        // Header row
        JPanel headerRow = new JPanel(new BorderLayout());
        headerRow.setBackground(BG_DARK);
        headerRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        headerRow.setBorder(BorderFactory.createEmptyBorder(0, 12, 4, 12));
        JLabel hdrLeft = createLabel("  #     TITLE", FONT_SMALL, TEXT_DIM);
        JLabel hdrRight = createLabel("DURATION    ", FONT_SMALL, TEXT_DIM);
        headerRow.add(hdrLeft, BorderLayout.WEST);
        headerRow.add(hdrRight, BorderLayout.EAST);
        listPanel.add(headerRow);
        JSeparator sep = new JSeparator();
        sep.setForeground(BG_CARD);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        listPanel.add(sep);

        int idx = 1;
        for (Track track : tracks) {
            JPanel row = createTrackRow(track, idx++);
            listPanel.add(row);
        }

        JScrollPane sp = new JScrollPane(listPanel);
        styleScrollPane(sp);
        return sp;
    }

    private JPanel createTrackRow(Track track, int index) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBackground(BG_DARK);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        row.setBorder(BorderFactory.createEmptyBorder(4, 12, 4, 12));
        row.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Left: index + title + artist
        String indexStr = String.format("%-4d", index);
        String titleArtist = track.getTitle() + "  \u2022  " + track.getArtistName();
        JLabel left = createLabel(indexStr + "  " + titleArtist, FONT_BODY, TEXT_PRIMARY);

        // Right: like btn + duration
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightPanel.setOpaque(false);
        JButton likeBtn = new JButton(track.isLiked() ? "[Liked]" : "[Like]");
        likeBtn.setFont(FONT_SMALL);
        likeBtn.setForeground(track.isLiked() ? LIKED_RED : TEXT_DIM);
        likeBtn.setBackground(BG_DARK);
        likeBtn.setBorderPainted(false);
        likeBtn.setFocusPainted(false);
        likeBtn.setContentAreaFilled(false);
        likeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        likeBtn.addActionListener(e -> {
            user.toggleLike(track);
            likeBtn.setText(track.isLiked() ? "[Liked]" : "[Like]");
            likeBtn.setForeground(track.isLiked() ? LIKED_RED : TEXT_DIM);
        });
        JLabel dur = createLabel(track.getFormattedDuration(), FONT_SMALL, TEXT_SECONDARY);
        rightPanel.add(likeBtn);
        rightPanel.add(dur);

        row.add(left, BorderLayout.CENTER);
        row.add(rightPanel, BorderLayout.EAST);

        // Hover effect
        row.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                row.setBackground(BG_CARD);
                left.setForeground(GREEN);
            }

            public void mouseExited(MouseEvent e) {
                row.setBackground(BG_DARK);
                left.setForeground(TEXT_PRIMARY);
            }

            public void mouseClicked(MouseEvent e) {
                if (e.getSource() != likeBtn)
                    playTrack(track);
            }
        });

        return row;
    }

    // ===== ARTISTS PAGE =====
    private JPanel createArtistsPage() {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(BG_DARK);
        page.setBorder(BorderFactory.createEmptyBorder(20, 24, 10, 24));

        page.add(createLabel("Artists", FONT_TITLE, TEXT_PRIMARY), BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(0, 4, 16, 16));
        grid.setBackground(BG_DARK);
        grid.setBorder(BorderFactory.createEmptyBorder(16, 0, 0, 0));

        for (Artist artist : library.getAllArtists()) {
            JPanel card = new JPanel();
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setBackground(BG_CARD);
            card.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
            card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

            // Circle avatar placeholder
            JPanel avatar = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D) g;
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(new Color(60, 60, 60));
                    g2.fillOval(10, 0, 60, 60);
                    g2.setColor(TEXT_SECONDARY);
                    g2.setFont(new Font("Segoe UI", Font.BOLD, 22));
                    String initial = artist.getName().substring(0, 1);
                    FontMetrics fm = g2.getFontMetrics();
                    g2.drawString(initial, 10 + 30 - fm.stringWidth(initial) / 2, 35);
                }
            };
            avatar.setOpaque(false);
            avatar.setPreferredSize(new Dimension(80, 65));
            avatar.setMaximumSize(new Dimension(80, 65));
            avatar.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel name = createLabel(artist.getName(), FONT_SUBHEADING, TEXT_PRIMARY);
            name.setAlignmentX(Component.CENTER_ALIGNMENT);
            JLabel info = createLabel(artist.getGenre() + " \u2022 " + artist.getFormattedListeners(), FONT_SMALL,
                    TEXT_SECONDARY);
            info.setAlignmentX(Component.CENTER_ALIGNMENT);

            card.add(avatar);
            card.add(Box.createVerticalStrut(8));
            card.add(name);
            card.add(Box.createVerticalStrut(4));
            card.add(info);

            card.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    card.setBackground(BG_CARD_HOVER);
                }

                public void mouseExited(MouseEvent e) {
                    card.setBackground(BG_CARD);
                }

                public void mouseClicked(MouseEvent e) {
                    showArtistDetail(artist);
                }
            });

            grid.add(card);
        }

        JScrollPane sp = new JScrollPane(grid);
        styleScrollPane(sp);
        page.add(sp, BorderLayout.CENTER);
        return page;
    }

    private void showArtistDetail(Artist artist) {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(BG_DARK);
        page.setBorder(BorderFactory.createEmptyBorder(20, 24, 10, 24));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_DARK);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));
        JButton backBtn = createDarkButton("< Back");
        backBtn.addActionListener(e -> contentLayout.show(contentPanel, "ARTISTS"));
        header.add(backBtn, BorderLayout.WEST);
        JLabel name = createLabel(artist.getName(), FONT_TITLE, TEXT_PRIMARY);
        header.add(name, BorderLayout.CENTER);
        JLabel info = createLabel(artist.getGenre() + " \u2022 " + artist.getFormattedListeners() + " listeners",
                FONT_BODY, TEXT_SECONDARY);
        header.add(info, BorderLayout.SOUTH);
        page.add(header, BorderLayout.NORTH);

        JPanel albumsPanel = new JPanel();
        albumsPanel.setLayout(new BoxLayout(albumsPanel, BoxLayout.Y_AXIS));
        albumsPanel.setBackground(BG_DARK);

        for (Album album : artist.getAlbums()) {
            JLabel albumLabel = createLabel("\u25CF " + album.getTitle() + " (" + album.getReleaseYear() + ") \u2014 "
                    + album.getTracks().size() + " tracks", FONT_SUBHEADING, GREEN);
            albumLabel.setBorder(BorderFactory.createEmptyBorder(12, 0, 4, 0));
            albumLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            albumsPanel.add(albumLabel);

            int idx = 1;
            for (Track t : album.getTracks()) {
                JPanel row = createTrackRow(t, idx++);
                row.setAlignmentX(Component.LEFT_ALIGNMENT);
                albumsPanel.add(row);
            }
        }

        JScrollPane sp = new JScrollPane(albumsPanel);
        styleScrollPane(sp);
        page.add(sp, BorderLayout.CENTER);

        contentPanel.add(page, "ARTIST_DETAIL");
        contentLayout.show(contentPanel, "ARTIST_DETAIL");
    }

    // ===== ALBUMS PAGE =====
    private JPanel createAlbumsPage() {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(BG_DARK);
        page.setBorder(BorderFactory.createEmptyBorder(20, 24, 10, 24));
        page.add(createLabel("Albums", FONT_TITLE, TEXT_PRIMARY), BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(0, 4, 16, 16));
        grid.setBackground(BG_DARK);
        grid.setBorder(BorderFactory.createEmptyBorder(16, 0, 0, 0));

        for (Album album : library.getAllAlbums()) {
            JPanel card = new JPanel();
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setBackground(BG_CARD);
            card.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
            card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

            JPanel cover = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D) g;
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    GradientPaint gp = new GradientPaint(0, 0,
                            new Color(40 + album.getTitle().hashCode() % 80, 60, 120), getWidth(), getHeight(),
                            new Color(30, 100, 60 + album.getTitle().hashCode() % 60));
                    g2.setPaint(gp);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                    g2.setColor(TEXT_PRIMARY);
                    g2.setFont(new Font("Segoe UI", Font.BOLD, 14));
                    FontMetrics fm = g2.getFontMetrics();
                    String t = album.getTitle().length() > 18 ? album.getTitle().substring(0, 16) + ".."
                            : album.getTitle();
                    g2.drawString(t, (getWidth() - fm.stringWidth(t)) / 2, getHeight() / 2 + 5);
                }
            };
            cover.setPreferredSize(new Dimension(120, 90));
            cover.setMaximumSize(new Dimension(200, 90));
            cover.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel name = createLabel(album.getTitle(), FONT_SUBHEADING, TEXT_PRIMARY);
            name.setAlignmentX(Component.CENTER_ALIGNMENT);
            JLabel info2 = createLabel(album.getArtistName() + " \u2022 " + album.getReleaseYear(), FONT_SMALL,
                    TEXT_SECONDARY);
            info2.setAlignmentX(Component.CENTER_ALIGNMENT);

            card.add(cover);
            card.add(Box.createVerticalStrut(8));
            card.add(name);
            card.add(Box.createVerticalStrut(2));
            card.add(info2);

            card.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    card.setBackground(BG_CARD_HOVER);
                }

                public void mouseExited(MouseEvent e) {
                    card.setBackground(BG_CARD);
                }

                public void mouseClicked(MouseEvent e) {
                    showAlbumDetail(album);
                }
            });

            grid.add(card);
        }

        JScrollPane sp = new JScrollPane(grid);
        styleScrollPane(sp);
        page.add(sp, BorderLayout.CENTER);
        return page;
    }

    private void showAlbumDetail(Album album) {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(BG_DARK);
        page.setBorder(BorderFactory.createEmptyBorder(20, 24, 10, 24));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_DARK);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));
        JButton backBtn = createDarkButton("< Back");
        backBtn.addActionListener(e -> contentLayout.show(contentPanel, "ALBUMS"));

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(BG_DARK);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 0));
        titlePanel.add(createLabel(album.getTitle(), FONT_TITLE, TEXT_PRIMARY));
        titlePanel
                .add(createLabel(
                        album.getArtistName() + " \u2022 " + album.getReleaseYear() + " \u2022 "
                                + album.getTracks().size() + " songs \u2022 " + album.getFormattedTotalDuration(),
                        FONT_BODY, TEXT_SECONDARY));

        JButton playAllBtn = createGreenButton("> Play All");
        playAllBtn.addActionListener(e -> {
            player.clearQueue();
            List<Track> t = album.getTracks();
            if (!t.isEmpty()) {
                playTrack(t.get(0));
                for (int i = 1; i < t.size(); i++)
                    player.addToQueue(t.get(i));
            }
            updateQueuePanel();
        });

        header.add(backBtn, BorderLayout.WEST);
        header.add(titlePanel, BorderLayout.CENTER);
        header.add(playAllBtn, BorderLayout.EAST);
        page.add(header, BorderLayout.NORTH);
        page.add(createTrackListPanel(album.getTracks()), BorderLayout.CENTER);

        contentPanel.add(page, "ALBUM_DETAIL");
        contentLayout.show(contentPanel, "ALBUM_DETAIL");
    }

    // ===== PLAYLISTS PAGE =====
    private JPanel createPlaylistsPage() {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(BG_DARK);
        page.setBorder(BorderFactory.createEmptyBorder(20, 24, 10, 24));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_DARK);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));
        header.add(createLabel("Your Playlists", FONT_TITLE, TEXT_PRIMARY), BorderLayout.WEST);
        JButton createBtn = createGreenButton("+ Create Playlist");
        createBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this, "Playlist name:", "New Playlist",
                    JOptionPane.PLAIN_MESSAGE);
            if (name != null && !name.trim().isEmpty()) {
                playlistService.createPlaylist(name.trim());
                contentPanel.add(createPlaylistsPage(), "PLAYLISTS");
                contentLayout.show(contentPanel, "PLAYLISTS");
            }
        });
        header.add(createBtn, BorderLayout.EAST);
        page.add(header, BorderLayout.NORTH);

        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(BG_DARK);

        List<Playlist> playlists = user.getPlaylists();
        if (playlists.isEmpty()) {
            JLabel empty = createLabel("No playlists yet. Create one!", FONT_BODY, TEXT_SECONDARY);
            empty.setBorder(BorderFactory.createEmptyBorder(40, 0, 0, 0));
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);
            listPanel.add(empty);
        } else {
            int idx = 0;
            for (Playlist pl : playlists) {
                final int plIdx = idx++;
                JPanel row = new JPanel(new BorderLayout());
                row.setBackground(BG_DARK);
                row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 56));
                row.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
                row.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

                JLabel plName = createLabel("\u266B " + pl.getName() + "  \u2022  " + pl.getTrackCount()
                        + " tracks  \u2022  " + pl.getFormattedTotalDuration(), FONT_BODY, TEXT_PRIMARY);

                JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
                btns.setOpaque(false);

                JButton addBtn = createDarkButton("+");
                addBtn.setToolTipText("Add track");
                addBtn.addActionListener(e -> showAddTrackToPlaylistDialog(plIdx));

                JButton renBtn = createDarkButton("Edit");
                renBtn.setToolTipText("Rename");
                renBtn.addActionListener(e -> {
                    String newName = JOptionPane.showInputDialog(this, "New name:", pl.getName());
                    if (newName != null && !newName.trim().isEmpty()) {
                        playlistService.renamePlaylist(plIdx, newName.trim());
                        contentPanel.add(createPlaylistsPage(), "PLAYLISTS");
                        contentLayout.show(contentPanel, "PLAYLISTS");
                    }
                });

                JButton delBtn = createStyledButton("Del", LIKED_RED, TEXT_PRIMARY);
                delBtn.setToolTipText("Delete");
                delBtn.addActionListener(e -> {
                    int confirm = JOptionPane.showConfirmDialog(this, "Delete '" + pl.getName() + "'?", "Delete",
                            JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        playlistService.deletePlaylist(plIdx);
                        contentPanel.add(createPlaylistsPage(), "PLAYLISTS");
                        contentLayout.show(contentPanel, "PLAYLISTS");
                    }
                });

                btns.add(addBtn);
                btns.add(renBtn);
                btns.add(delBtn);

                row.add(plName, BorderLayout.CENTER);
                row.add(btns, BorderLayout.EAST);

                row.addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) {
                        row.setBackground(BG_CARD);
                    }

                    public void mouseExited(MouseEvent e) {
                        row.setBackground(BG_DARK);
                    }

                    public void mouseClicked(MouseEvent e) {
                        showPlaylistDetail(plIdx);
                    }
                });

                listPanel.add(row);
            }
        }

        JScrollPane sp = new JScrollPane(listPanel);
        styleScrollPane(sp);
        page.add(sp, BorderLayout.CENTER);
        return page;
    }

    private void showAddTrackToPlaylistDialog(int plIdx) {
        List<Track> allTracks = library.getAllTracks();
        String[] trackNames = new String[allTracks.size()];
        for (int i = 0; i < allTracks.size(); i++) {
            trackNames[i] = allTracks.get(i).getTitle() + " - " + allTracks.get(i).getArtistName();
        }
        String selected = (String) JOptionPane.showInputDialog(this, "Select a track:", "Add Track",
                JOptionPane.PLAIN_MESSAGE, null, trackNames, trackNames[0]);
        if (selected != null) {
            int tIdx = java.util.Arrays.asList(trackNames).indexOf(selected);
            boolean added = playlistService.addTrackToPlaylist(plIdx, allTracks.get(tIdx));
            if (!added)
                JOptionPane.showMessageDialog(this, "Track already in playlist!");
            contentPanel.add(createPlaylistsPage(), "PLAYLISTS");
            contentLayout.show(contentPanel, "PLAYLISTS");
        }
    }

    private void showPlaylistDetail(int plIdx) {
        Playlist pl = playlistService.getPlaylist(plIdx);
        if (pl == null)
            return;

        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(BG_DARK);
        page.setBorder(BorderFactory.createEmptyBorder(20, 24, 10, 24));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_DARK);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));
        JButton backBtn = createDarkButton("< Back");
        backBtn.addActionListener(e -> {
            contentPanel.add(createPlaylistsPage(), "PLAYLISTS");
            contentLayout.show(contentPanel, "PLAYLISTS");
        });
        header.add(backBtn, BorderLayout.WEST);
        header.add(createLabel(pl.getName(), FONT_TITLE, TEXT_PRIMARY), BorderLayout.CENTER);

        JButton playAllBtn = createGreenButton("> Play All");
        playAllBtn.addActionListener(e -> {
            List<Track> t = pl.getTracks();
            if (!t.isEmpty()) {
                player.clearQueue();
                playTrack(t.get(0));
                for (int i = 1; i < t.size(); i++)
                    player.addToQueue(t.get(i));
                updateQueuePanel();
            }
        });
        header.add(playAllBtn, BorderLayout.EAST);
        page.add(header, BorderLayout.NORTH);

        if (pl.getTracks().isEmpty()) {
            JLabel empty = createLabel("This playlist is empty. Add some tracks!", FONT_BODY, TEXT_SECONDARY);
            empty.setBorder(BorderFactory.createEmptyBorder(40, 0, 0, 0));
            page.add(empty, BorderLayout.CENTER);
        } else {
            page.add(createTrackListPanel(pl.getTracks()), BorderLayout.CENTER);
        }

        contentPanel.add(page, "PLAYLIST_DETAIL");
        contentLayout.show(contentPanel, "PLAYLIST_DETAIL");
    }

    // ===== SEARCH PAGE =====
    private JPanel createSearchPage() {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(BG_DARK);
        page.setBorder(BorderFactory.createEmptyBorder(20, 24, 10, 24));

        JPanel header = new JPanel(new BorderLayout(12, 0));
        header.setBackground(BG_DARK);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));
        header.add(createLabel("Search", FONT_TITLE, TEXT_PRIMARY), BorderLayout.NORTH);

        JTextField searchField = createSearchField("Search songs, artists, albums, genres...");
        JPanel resultsPanel = new JPanel();
        resultsPanel.setLayout(new BoxLayout(resultsPanel, BoxLayout.Y_AXIS));
        resultsPanel.setBackground(BG_DARK);

        searchField.addActionListener(e -> {
            String query = searchField.getText().trim();
            resultsPanel.removeAll();
            if (!query.isEmpty()) {
                List<Track> results = library.search(query);
                if (results.isEmpty()) {
                    resultsPanel
                            .add(createLabel("  No results found for \"" + query + "\"", FONT_BODY, TEXT_SECONDARY));
                } else {
                    resultsPanel.add(createLabel("  " + results.size() + " results", FONT_SMALL, TEXT_DIM));
                    resultsPanel.add(Box.createVerticalStrut(8));
                    int idx = 1;
                    for (Track t : results) {
                        resultsPanel.add(createTrackRow(t, idx++));
                    }
                }
            }
            resultsPanel.revalidate();
            resultsPanel.repaint();
        });

        header.add(searchField, BorderLayout.SOUTH);
        page.add(header, BorderLayout.NORTH);

        // Genre chips
        JPanel genrePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        genrePanel.setBackground(BG_DARK);
        for (String genre : library.getAllGenres()) {
            JButton chip = createDarkButton(genre);
            chip.addActionListener(e -> {
                searchField.setText(genre);
                searchField.postActionEvent();
            });
            genrePanel.add(chip);
        }

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(BG_DARK);
        centerPanel.add(genrePanel, BorderLayout.NORTH);
        JScrollPane sp = new JScrollPane(resultsPanel);
        styleScrollPane(sp);
        centerPanel.add(sp, BorderLayout.CENTER);
        page.add(centerPanel, BorderLayout.CENTER);

        return page;
    }

    // ===== SUBSCRIPTION PAGE =====
    private JPanel createSubscriptionPage() {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(BG_DARK);
        page.setBorder(BorderFactory.createEmptyBorder(20, 24, 10, 24));
        page.add(createLabel("Subscription Plans", FONT_TITLE, TEXT_PRIMARY), BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(1, 4, 16, 0));
        grid.setBackground(BG_DARK);
        grid.setBorder(BorderFactory.createEmptyBorder(24, 0, 0, 0));

        Subscription current = user.getSubscription();
        for (Subscription plan : Subscription.values()) {
            boolean isCurrent = plan == current;
            JPanel card = new JPanel();
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setBackground(isCurrent ? new Color(30, 60, 30) : BG_CARD);
            card.setBorder(BorderFactory.createCompoundBorder(
                    isCurrent ? BorderFactory.createLineBorder(GREEN, 2) : BorderFactory.createLineBorder(BG_CARD, 1),
                    BorderFactory.createEmptyBorder(20, 16, 20, 16)));

            JLabel planName = createLabel(plan.getDisplayName(), FONT_HEADING, isCurrent ? GREEN : TEXT_PRIMARY);

            planName.setAlignmentX(Component.CENTER_ALIGNMENT);
            JLabel price = createLabel(plan.getFormattedPrice(), FONT_TITLE, TEXT_PRIMARY);
            price.setAlignmentX(Component.CENTER_ALIGNMENT);

            String skipText = plan.hasUnlimitedSkips() ? "[Y] Unlimited skips"
                    : "[-] " + plan.getMaxSkipsPerHour() + " skips/hour";
            String offlineText = plan.hasOfflineMode() ? "[Y] Offline mode" : "[X] No offline";
            String adText = plan.isAdFree() ? "[Y] Ad-free" : "[X] With ads";
            JLabel f1 = createLabel(skipText, FONT_BODY, plan.hasUnlimitedSkips() ? GREEN : TEXT_SECONDARY);
            f1.setAlignmentX(Component.CENTER_ALIGNMENT);
            JLabel f2 = createLabel(offlineText, FONT_BODY, plan.hasOfflineMode() ? GREEN : TEXT_SECONDARY);
            f2.setAlignmentX(Component.CENTER_ALIGNMENT);
            JLabel f3 = createLabel(adText, FONT_BODY, plan.isAdFree() ? GREEN : TEXT_SECONDARY);
            f3.setAlignmentX(Component.CENTER_ALIGNMENT);
            JLabel desc = createLabel(plan.getDescription(), FONT_SMALL, TEXT_DIM);
            desc.setAlignmentX(Component.CENTER_ALIGNMENT);

            card.add(planName);
            card.add(Box.createVerticalStrut(8));
            card.add(price);
            card.add(Box.createVerticalStrut(16));
            card.add(f1);
            card.add(Box.createVerticalStrut(4));
            card.add(f2);
            card.add(Box.createVerticalStrut(4));
            card.add(f3);
            card.add(Box.createVerticalStrut(12));
            card.add(desc);
            card.add(Box.createVerticalStrut(16));

            if (isCurrent) {
                JLabel cur = createLabel(">> Current Plan <<", FONT_BUTTON, GREEN);
                cur.setAlignmentX(Component.CENTER_ALIGNMENT);
                card.add(cur);
            } else {
                JButton selectBtn = createGreenButton("Select");
                selectBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
                selectBtn.addActionListener(e -> {
                    subscriptionService.purchasePlan(plan);
                    contentPanel.add(createSubscriptionPage(), "SUBSCRIPTION");
                    contentLayout.show(contentPanel, "SUBSCRIPTION");
                    updatePlayerBar();
                });
                card.add(selectBtn);
            }

            grid.add(card);
        }

        JScrollPane sp = new JScrollPane(grid);
        styleScrollPane(sp);
        page.add(sp, BorderLayout.CENTER);
        return page;
    }

    // ===== PROFILE PAGE =====
    private JPanel createProfilePage() {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(BG_DARK);
        page.setBorder(BorderFactory.createEmptyBorder(20, 24, 10, 24));

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(BG_CARD);
        card.setBorder(BorderFactory.createEmptyBorder(32, 32, 32, 32));
        card.setMaximumSize(new Dimension(500, 400));

        JLabel avatar = createLabel("@", new Font("Segoe UI", Font.BOLD, 48), GREEN);
        avatar.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(avatar);
        card.add(Box.createVerticalStrut(12));
        JLabel uname = createLabel(user.getUsername(), FONT_TITLE, TEXT_PRIMARY);
        uname.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(uname);
        card.add(Box.createVerticalStrut(4));
        JLabel email = createLabel(user.getEmail(), FONT_BODY, TEXT_SECONDARY);
        email.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(email);
        card.add(Box.createVerticalStrut(20));

        String[][] info = {
                { "Plan", user.getSubscription().getDisplayName() },
                { "Playlists", String.valueOf(user.getPlaylists().size()) },
                { "Liked Songs", String.valueOf(user.getLikedTracks().size()) },
                { "Skips Remaining",
                        user.getSkipsRemaining() == -1 ? "Unlimited" : String.valueOf(user.getSkipsRemaining()) },
        };
        for (String[] row : info) {
            JPanel r = new JPanel(new BorderLayout());
            r.setOpaque(false);
            r.setMaximumSize(new Dimension(350, 30));
            r.setAlignmentX(Component.CENTER_ALIGNMENT);
            r.add(createLabel(row[0], FONT_BODY, TEXT_SECONDARY), BorderLayout.WEST);
            r.add(createLabel(row[1], FONT_BODY, TEXT_PRIMARY), BorderLayout.EAST);
            card.add(r);
            card.add(Box.createVerticalStrut(6));
        }

        JPanel wrapper = new JPanel();
        wrapper.setBackground(BG_DARK);
        wrapper.add(card);
        page.add(wrapper, BorderLayout.CENTER);
        return page;
    }

    // ===== LIKED SONGS PAGE =====
    private JPanel createLikedPage() {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(BG_DARK);
        page.setBorder(BorderFactory.createEmptyBorder(20, 24, 10, 24));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_DARK);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));
        header.add(createLabel("\u2665 Liked Songs", FONT_TITLE, LIKED_RED), BorderLayout.WEST);
        header.add(createLabel(user.getLikedTracks().size() + " songs", FONT_BODY, TEXT_SECONDARY), BorderLayout.EAST);
        page.add(header, BorderLayout.NORTH);

        if (user.getLikedTracks().isEmpty()) {
            JLabel empty = createLabel("No liked songs yet. Click the heart icon on any track!", FONT_BODY,
                    TEXT_SECONDARY);
            empty.setBorder(BorderFactory.createEmptyBorder(40, 0, 0, 0));
            page.add(empty, BorderLayout.CENTER);
        } else {
            page.add(createTrackListPanel(user.getLikedTracks()), BorderLayout.CENTER);
        }
        return page;
    }

    // ===== PLAYER BAR =====
    private JPanel createPlayerBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(PLAYER_BG);
        bar.setPreferredSize(new Dimension(0, 80));
        bar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, BG_CARD));

        // Left: now playing info
        JPanel leftInfo = new JPanel();
        leftInfo.setLayout(new BoxLayout(leftInfo, BoxLayout.Y_AXIS));
        leftInfo.setBackground(PLAYER_BG);
        leftInfo.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        leftInfo.setPreferredSize(new Dimension(280, 80));
        nowPlayingTitle = createLabel("No track playing", FONT_SUBHEADING, TEXT_PRIMARY);
        nowPlayingArtist = createLabel("Select a track to play", FONT_SMALL, TEXT_SECONDARY);
        nowPlayingAlbum = createLabel("", FONT_SMALL, TEXT_DIM);
        leftInfo.add(nowPlayingTitle);
        leftInfo.add(nowPlayingArtist);
        leftInfo.add(nowPlayingAlbum);
        bar.add(leftInfo, BorderLayout.WEST);

        // Center: controls + progress
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(PLAYER_BG);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 4));
        controls.setBackground(PLAYER_BG);

        JButton prevBtn = createDarkButton("  <<  ");
        playPauseBtn = createGreenButton("  >  ");
        JButton nextBtn = createDarkButton("  >>  ");
        JButton stopBtn = createDarkButton("Stop");

        playPauseBtn.addActionListener(e -> {
            if (player.isPlaying()) {
                player.pause();
                playPauseBtn.setText("  >  ");
                stopTimer();
            } else if (player.getCurrentTrack() != null) {
                player.resume();
                playPauseBtn.setText("  ||  ");
                startTimer();
            }
        });
        nextBtn.addActionListener(e -> {
            if (player.skip())
                updatePlayerBar();
            else
                JOptionPane.showMessageDialog(this, "Skip limit reached for this hour!", "Skip Limit",
                        JOptionPane.WARNING_MESSAGE);
        });
        stopBtn.addActionListener(e -> {
            player.stop();
            stopTimer();
            updatePlayerBar();
        });

        controls.add(prevBtn);
        controls.add(playPauseBtn);
        controls.add(nextBtn);
        controls.add(stopBtn);
        controls.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(Box.createVerticalStrut(8));
        center.add(controls);

        progressBar = new JProgressBar(0, 100);
        progressBar.setValue(0);
        progressBar.setBackground(BG_CARD);
        progressBar.setForeground(GREEN);
        progressBar.setBorderPainted(false);
        progressBar.setPreferredSize(new Dimension(400, 4));
        progressBar.setMaximumSize(new Dimension(500, 4));
        progressBar.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(Box.createVerticalStrut(4));
        center.add(progressBar);

        bar.add(center, BorderLayout.CENTER);

        // Right: queue info
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 20));
        right.setBackground(PLAYER_BG);
        right.setPreferredSize(new Dimension(200, 80));
        JButton queueBtn = createDarkButton("Queue: 0");
        queueBtn.addActionListener(e -> showQueueDialog());
        right.add(queueBtn);
        bar.add(right, BorderLayout.EAST);

        return bar;
    }

    private void showQueueDialog() {
        Queue<Track> queue = player.getQueue();
        if (queue.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Queue is empty.", "Queue", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        StringBuilder sb = new StringBuilder("Upcoming tracks:\n\n");
        int i = 1;
        for (Track t : queue) {
            sb.append(i++).append(". ").append(t.getTitle()).append(" - ").append(t.getArtistName()).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString(), "Queue (" + queue.size() + " tracks)",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // ===== PLAYBACK LOGIC =====
    private void playTrack(Track track) {
        player.play(track);
        playbackProgress = 0;
        updatePlayerBar();
        playPauseBtn.setText("  ||  ");
        startTimer();
    }

    private void updatePlayerBar() {
        Track t = player.getCurrentTrack();
        if (t != null) {
            nowPlayingTitle.setText("\u266B " + t.getTitle());
            nowPlayingArtist.setText(t.getArtistName());
            nowPlayingAlbum.setText(t.getAlbumTitle());
        } else {
            nowPlayingTitle.setText("No track playing");
            nowPlayingArtist.setText("Select a track to play");
            nowPlayingAlbum.setText("");
            playPauseBtn.setText("  >  ");
            progressBar.setValue(0);
        }
        updateQueuePanel();
    }

    private void updateQueuePanel() {
        // Update queue button text in player bar
        Component[] comps = playerPanel.getComponents();
        for (Component c : comps) {
            if (c instanceof JPanel) {
                for (Component c2 : ((JPanel) c).getComponents()) {
                    if (c2 instanceof JButton && ((JButton) c2).getText().startsWith("Queue")) {
                        ((JButton) c2).setText("Queue: " + player.getQueue().size());
                    }
                }
            }
        }
    }

    private void startTimer() {
        if (playbackTimer != null)
            playbackTimer.stop();
        playbackTimer = new Timer(300, e -> {
            if (player.isPlaying() && player.getCurrentTrack() != null) {
                playbackProgress += 3;
                if (playbackProgress >= 100) {
                    playbackProgress = 0;
                    Track next = player.playNext();
                    if (next == null) {
                        player.stop();
                        stopTimer();
                    }
                    updatePlayerBar();
                }
                progressBar.setValue(playbackProgress);
            }
        });
        playbackTimer.start();
    }

    private void stopTimer() {
        if (playbackTimer != null) {
            playbackTimer.stop();
        }
    }

    // ===== LAUNCH =====
    public static void launch() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            SwingUI ui = new SwingUI();
            ui.setVisible(true);
        });
    }
}
