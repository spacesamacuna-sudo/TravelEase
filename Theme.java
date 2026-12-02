package travelease;

import javax.swing.*;
import java.awt.*;

public final class Theme {

    private Theme() {
    }

    public static final Color NAVY = new Color(17, 37, 66);
    public static final Color NAVY_LIGHT = new Color(32, 74, 133);
    public static final Color ACCENT = new Color(30, 91, 168);
    public static final Color PAGE_BG = new Color(243, 245, 249);
    public static final Color SIDEBAR_BG = new Color(250, 251, 253);
    public static final Color LINE = new Color(218, 224, 234);
    public static final Color ROW_LINE = new Color(235, 239, 245);
    public static final Color INPUT_LINE = new Color(203, 210, 222);
    public static final Color TEXT = new Color(30, 41, 59);
    public static final Color TEXT_MUTED = new Color(100, 112, 130);
    public static final Color SELECT_BG = new Color(228, 237, 250);
    public static final Color HEADER_BG = new Color(241, 244, 248);

    public static final Color GREEN = new Color(22, 120, 76);
    public static final Color GREEN_SOFT = new Color(222, 243, 232);
    public static final Color AMBER = new Color(150, 92, 0);
    public static final Color AMBER_SOFT = new Color(253, 240, 214);
    public static final Color RED = new Color(180, 45, 45);
    public static final Color RED_SOFT = new Color(251, 226, 226);

    public static final String ALL_STATUSES = "All Statuses";
    public static final String PESO = "₱";

    public static Font font(int style, int size) {
        return new Font("Segoe UI", style, size);
    }

    public static String peso(double value) {
        return String.format("%s%,.2f", PESO, value);
    }

    public static Color statusForeground(String status) {
        switch (status) {
            case "Confirmed": return GREEN;
            case "Cancelled": return RED;
            default: return AMBER;
        }
    }

    public static Color statusBackground(String status) {
        switch (status) {
            case "Confirmed": return GREEN_SOFT;
            case "Cancelled": return RED_SOFT;
            default: return AMBER_SOFT;
        }
    }

    public static Color shade(Color c, int delta) {
        return new Color(
                Math.max(0, Math.min(255, c.getRed() + delta)),
                Math.max(0, Math.min(255, c.getGreen() + delta)),
                Math.max(0, Math.min(255, c.getBlue() + delta)));
    }

    public static String esc(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    public static final Color[] PALETTE = {
            ACCENT, new Color(13, 148, 136), new Color(217, 119, 6),
            new Color(124, 77, 200), new Color(219, 68, 110)
    };

    public static void paintBackdrop(Graphics2D g2, int w, int h) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setPaint(new GradientPaint(0, 0, new Color(247, 249, 253), 0, h, new Color(234, 240, 249)));
        g2.fillRect(0, 0, w, h);

        g2.setColor(new Color(30, 91, 168, 16));
        g2.fillOval(w - 300, -150, 420, 420);
        g2.setColor(new Color(13, 148, 136, 14));
        g2.fillOval(-150, h - 260, 400, 400);
        g2.setColor(new Color(217, 119, 6, 10));
        g2.fillOval(w - 180, h / 2, 240, 240);
        g2.setColor(new Color(124, 77, 200, 9));
        g2.fillOval(w / 2 - 120, h - 140, 260, 260);

        g2.setStroke(new BasicStroke(1.4f));
        for (int i = 1; i <= 4; i++) {
            int r = 70 + i * 55;
            g2.setColor(new Color(30, 91, 168, 26 - i * 4));
            g2.drawOval(w - 40 - r, h - 30 - r, r * 2, r * 2);
        }

        g2.setColor(new Color(30, 91, 168, 20));
        for (int x = 14; x < w; x += 26) {
            for (int y = 14; y < h; y += 26) {
                double fade = 1.0 - Math.min(1.0, Math.hypot(w - x, y) / Math.max(w, h));
                if (fade > 0.15) {
                    int size = fade > 0.55 ? 3 : 2;
                    g2.fillOval(x, y, size, size);
                }
            }
        }

        g2.setColor(new Color(30, 91, 168, 38));
        g2.setStroke(new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND,
                10f, new float[]{4f, 9f}, 0f));
        g2.draw(new java.awt.geom.QuadCurve2D.Float(-10, h - 90, w * 0.35f, h * 0.55f, w * 0.72f, h - 70));

        int px = (int) (w * 0.72f);
        int py = h - 70;
        Polygon plane = new Polygon(
                new int[]{px, px - 16, px - 9, px - 16},
                new int[]{py, py - 8, py, py + 8}, 4);
        g2.setColor(new Color(30, 91, 168, 60));
        g2.fillPolygon(plane);
    }

    public static Color tint(Color c, double amount) {
        return new Color(
                (int) (c.getRed() + (255 - c.getRed()) * amount),
                (int) (c.getGreen() + (255 - c.getGreen()) * amount),
                (int) (c.getBlue() + (255 - c.getBlue()) * amount));
    }

    public static void drawGlyph(Graphics2D g2, int type, String text, Color fg, int x, int y, int s) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setColor(fg);
        g2.setStroke(new BasicStroke(Math.max(1.6f, s / 14f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        switch (type) {
            case 0:
                for (int i = 0; i < 3; i++) {
                    int yy = y + (int) (s * (0.32 + 0.18 * i));
                    g2.drawLine(x + (int) (s * 0.28), yy, x + (int) (s * 0.72), yy);
                }
                break;
            case 1:
                g2.drawPolyline(
                        new int[]{x + (int) (s * 0.28), x + (int) (s * 0.45), x + (int) (s * 0.72)},
                        new int[]{y + (int) (s * 0.52), y + (int) (s * 0.68), y + (int) (s * 0.34)}, 3);
                break;
            case 2: {
                int r = (int) (s * 0.22);
                int cx = x + s / 2;
                int cy = y + s / 2;
                g2.drawOval(cx - r, cy - r, 2 * r, 2 * r);
                g2.drawLine(cx, cy, cx, cy - (int) (r * 0.6));
                g2.drawLine(cx, cy, cx + (int) (r * 0.5), cy);
                break;
            }
            case 5: {
                int q = Math.max(3, (int) (s * 0.2));
                int a = x + (int) (s * 0.27);
                int b = x + (int) (s * 0.53);
                int c = y + (int) (s * 0.27);
                int d = y + (int) (s * 0.53);
                g2.fillRoundRect(a, c, q, q, 3, 3);
                g2.fillRoundRect(b, c, q, q, 3, 3);
                g2.fillRoundRect(a, d, q, q, 3, 3);
                g2.fillRoundRect(b, d, q, q, 3, 3);
                break;
            }
            case 6:
                g2.drawLine(x + s / 2, y + (int) (s * 0.28), x + s / 2, y + (int) (s * 0.72));
                g2.drawLine(x + (int) (s * 0.28), y + s / 2, x + (int) (s * 0.72), y + s / 2);
                break;
            default: {
                g2.setFont(font(Font.BOLD, Math.max(10, (int) (s * 0.46))));
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(text, x + (s - fm.stringWidth(text)) / 2,
                        y + (s - fm.getHeight()) / 2 + fm.getAscent());
                break;
            }
        }
    }
}
