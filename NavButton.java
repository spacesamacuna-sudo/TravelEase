package travelease;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import static travelease.Theme.*;

class NavButton extends JButton {
    private boolean active;
    private String badge = "";

    private final int icon;

    NavButton(String text, int icon) {
        super(text);
        this.icon = icon;
        setHorizontalAlignment(SwingConstants.LEFT);
        setFont(font(Font.PLAIN, 14));
        setForeground(new Color(71, 85, 105));
        setContentAreaFilled(false);
        setOpaque(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setRolloverEnabled(true);
        setBorder(new EmptyBorder(13, 52, 13, 20));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    void setActive(boolean active) {
        this.active = active;
        setForeground(active ? ACCENT : new Color(71, 85, 105));
        setFont(font(active ? Font.BOLD : Font.PLAIN, 14));
        repaint();
    }

    void setBadge(String badge) {
        this.badge = badge;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int inset = 10;
        int bw0 = getWidth() - inset * 2;
        if (active) {
            g2.setColor(SELECT_BG);
            g2.fillRoundRect(inset, 0, bw0, getHeight(), 12, 12);
            g2.setColor(ACCENT);
            g2.fillRoundRect(inset + 5, 10, 4, getHeight() - 20, 4, 4);
        } else if (getModel().isRollover()) {
            g2.setColor(new Color(238, 242, 248));
            g2.fillRoundRect(inset, 0, bw0, getHeight(), 12, 12);
        }
        drawGlyph(g2, icon, "", active ? ACCENT : new Color(100, 116, 139),
                inset + 18, (getHeight() - 22) / 2, 22);
        if (!badge.isEmpty()) {
            g2.setFont(font(Font.BOLD, 11));
            FontMetrics fm = g2.getFontMetrics();
            int bw = Math.max(24, fm.stringWidth(badge) + 14);
            int bh = 20;
            int bx = getWidth() - bw - inset - 10;
            int by = (getHeight() - bh) / 2;
            g2.setColor(active ? ACCENT : new Color(226, 232, 240));
            g2.fillRoundRect(bx, by, bw, bh, bh, bh);
            g2.setColor(active ? Color.WHITE : TEXT);
            g2.drawString(badge, bx + (bw - fm.stringWidth(badge)) / 2,
                    by + (bh - fm.getHeight()) / 2 + fm.getAscent());
        }
        g2.dispose();
        super.paintComponent(g);
    }
}
