package travelease;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import static travelease.Theme.*;

class Pill extends JLabel {
    private Color fill;
    private Color dot;

    Pill(String text, Color fill, Color textColor) {
        super(text, SwingConstants.LEFT);
        this.fill = fill;
        this.dot = textColor;
        setFont(font(Font.BOLD, 11));
        setForeground(textColor);
        setBorder(new EmptyBorder(4, 22, 4, 12));
        setOpaque(false);
    }

    void setColors(Color fill, Color textColor) {
        this.fill = fill;
        this.dot = textColor;
        setForeground(textColor);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(fill);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());
        g2.setColor(dot);
        g2.fillOval(10, (getHeight() - 7) / 2, 7, 7);
        g2.dispose();
        super.paintComponent(g);
    }
}
