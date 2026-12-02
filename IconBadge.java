package travelease;

import javax.swing.*;
import java.awt.*;
import static travelease.Theme.*;

class IconBadge extends JComponent {
    private final int type;
    private final String text;
    private final Color from;
    private final Color to;
    private final Color fg;
    private final int size;
    private final boolean round;

    IconBadge(int type, String text, Color from, Color to, Color fg, int size, boolean round) {
        this.type = type;
        this.text = text;
        this.from = from;
        this.to = to;
        this.fg = fg;
        this.size = size;
        this.round = round;
        Dimension d = new Dimension(size, size);
        setPreferredSize(d);
        setMinimumSize(d);
        setMaximumSize(d);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setPaint(new GradientPaint(0, 0, from, size, size, to));
        if (round) {
            g2.fillOval(0, 0, size - 1, size - 1);
        } else {
            g2.fillRoundRect(0, 0, size - 1, size - 1, size / 3, size / 3);
        }
        drawGlyph(g2, type, text, fg, 0, 0, size);
        g2.dispose();
    }
}
