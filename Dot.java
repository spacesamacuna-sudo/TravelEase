package travelease;

import javax.swing.*;
import java.awt.*;
import static travelease.Theme.*;

class Dot extends JComponent {
    private Color color;

    Dot(Color color) {
        this.color = color;
        setPreferredSize(new Dimension(10, 10));
    }

    void setColor(Color color) {
        this.color = color;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 60));
        g2.fillOval(0, 0, 10, 10);
        g2.setColor(color);
        g2.fillOval(2, 2, 6, 6);
        g2.dispose();
    }
}
