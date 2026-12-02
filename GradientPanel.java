package travelease;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import static travelease.Theme.*;

class GradientPanel extends JPanel {
    private final Color from;
    private final Color to;
    private final int arc;
    private final boolean decor;

    GradientPanel(Color from, Color to, int arc, boolean decor) {
        this.from = from;
        this.to = to;
        this.arc = arc;
        this.decor = decor;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth();
        int h = getHeight();
        Shape shape = arc > 0
                ? new RoundRectangle2D.Float(0, 0, w, h, arc, arc)
                : new Rectangle(0, 0, w, h);
        g2.setPaint(new GradientPaint(0, 0, from, w, 0, to));
        g2.fill(shape);
        if (decor) {
            g2.clip(shape);
            g2.setColor(new Color(255, 255, 255, 16));
            g2.fillOval(w - 230, -100, 280, 280);
            g2.setColor(new Color(255, 255, 255, 12));
            g2.fillOval(w - 380, h - 70, 190, 190);
            g2.setColor(new Color(255, 255, 255, 10));
            g2.fillOval(w - 110, h - 50, 150, 150);
        }
        g2.dispose();
        super.paintComponent(g);
    }
}
