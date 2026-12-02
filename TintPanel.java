package travelease;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import static travelease.Theme.*;

class TintPanel extends JPanel {
    private final Color fill;
    private final int arc;

    TintPanel(Color fill, int arc, int top, int left, int bottom, int right) {
        this.fill = fill;
        this.arc = arc;
        setOpaque(false);
        setBorder(new EmptyBorder(top, left, bottom, right));
    }

    @Override
    public Dimension getMaximumSize() {
        return new Dimension(Integer.MAX_VALUE, getPreferredSize().height);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(fill);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
        g2.dispose();
        super.paintComponent(g);
    }
}
