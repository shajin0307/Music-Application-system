package com.spotify.ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

/**
 * Spotify-inspired dark theme constants and utility methods.
 */
public class SpotifyTheme {
    // Colors
    public static final Color BG_DARK = new Color(18, 18, 18);
    public static final Color BG_SIDEBAR = new Color(0, 0, 0);
    public static final Color BG_CARD = new Color(40, 40, 40);
    public static final Color BG_CARD_HOVER = new Color(50, 50, 50);
    public static final Color BG_INPUT = new Color(44, 44, 44);
    public static final Color GREEN = new Color(30, 215, 96);
    public static final Color GREEN_HOVER = new Color(35, 240, 110);
    public static final Color TEXT_PRIMARY = new Color(255, 255, 255);
    public static final Color TEXT_SECONDARY = new Color(179, 179, 179);
    public static final Color TEXT_DIM = new Color(107, 107, 107);
    public static final Color PLAYER_BG = new Color(24, 24, 24);
    public static final Color ACCENT_BLUE = new Color(70, 130, 230);
    public static final Color ACCENT_PINK = new Color(232, 67, 147);
    public static final Color LIKED_RED = new Color(236, 72, 72);
    public static final Color BG_HOVER = new Color(35, 35, 35);

    // Fonts
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font FONT_HEADING = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font FONT_SUBHEADING = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 11);
    public static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_ICON = new Font("Segoe UI Emoji", Font.PLAIN, 18);

    public static JButton createStyledButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFont(FONT_BUTTON);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        btn.setOpaque(true);
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            Color origBg = bg;
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(origBg.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(origBg);
            }
        });
        return btn;
    }

    public static JButton createGreenButton(String text) {
        return createStyledButton(text, GREEN, Color.BLACK);
    }

    public static JButton createDarkButton(String text) {
        return createStyledButton(text, BG_CARD, TEXT_PRIMARY);
    }

    public static JPanel createCard() {
        JPanel card = new JPanel();
        card.setBackground(BG_CARD);
        card.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        return card;
    }

    public static JLabel createLabel(String text, Font font, Color color) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(font);
        lbl.setForeground(color);
        return lbl;
    }

    public static JTextField createSearchField(String placeholder) {
        JTextField field = new JTextField(20);
        field.setBackground(BG_INPUT);
        field.setForeground(TEXT_PRIMARY);
        field.setCaretColor(TEXT_PRIMARY);
        field.setFont(FONT_BODY);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BG_CARD, 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        field.setToolTipText(placeholder);
        return field;
    }

    public static void styleScrollPane(JScrollPane sp) {
        sp.setBorder(null);
        sp.getViewport().setBackground(BG_DARK);
        sp.setBackground(BG_DARK);
        sp.getVerticalScrollBar().setBackground(BG_DARK);
        sp.getVerticalScrollBar().setUI(new javax.swing.plaf.basic.BasicScrollBarUI() {
            @Override protected void configureScrollBarColors() {
                this.thumbColor = BG_CARD;
                this.trackColor = BG_DARK;
            }
            @Override protected JButton createDecreaseButton(int orientation) {
                return createZeroButton();
            }
            @Override protected JButton createIncreaseButton(int orientation) {
                return createZeroButton();
            }
            private JButton createZeroButton() {
                JButton b = new JButton();
                b.setPreferredSize(new Dimension(0, 0));
                return b;
            }
        });
    }
}
