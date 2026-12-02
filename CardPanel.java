package travelease;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.Area;
import java.awt.geom.RoundRectangle2D;
import static travelease.Theme.*;

class CardPanel extends JPanel {
    private static final int ARC = 14;
    private final Color fill;
    private Color accent;

    CardPanel(Color fill, int pad) {
        this.fill = fill;
        setOpaque(false);
        setBorder(new EmptyBorder(pad, pad, pad + 3, pad));
    }

    void setAccent(Color accent) {
        this.accent = accent;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth() - 1;
        int h = getHeight() - 4;

        for (int i = 3; i >= 1; i--) {
            g2.setColor(new Color(17, 37, 66, 9));
            g2.fillRoundRect(0, i, w, h, ARC, ARC);
        }

        g2.setColor(fill);
        g2.fillRoundRect(0, 0, w, h, ARC, ARC);

        if (accent != null) {
            Area bar = new Area(new RoundRectangle2D.Float(0, 0, w, h, ARC, ARC));
            bar.intersect(new Area(new Rectangle(0, 0, 5, h + 1)));
            g2.setColor(accent);
            g2.fill(bar);
        }
        g2.setColor(LINE);
        g2.drawRoundRect(0, 0, w, h, ARC, ARC);
        g2.dispose();
    }
}
