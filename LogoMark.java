package travelease;

import javax.swing.*;
import java.awt.*;
import static travelease.Theme.*;

class LogoMark extends JComponent {
    LogoMark() {
        setPreferredSize(new Dimension(42, 42));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setPaint(new GradientPaint(0, 0, shade(ACCENT, 40), 40, 40, shade(ACCENT, -10)));
        g2.fillRoundRect(0, 0, 40, 40, 14, 14);
        g2.setColor(new Color(255, 255, 255, 70));
        g2.drawRoundRect(0, 0, 39, 39, 14, 14);
        g2.setColor(Color.WHITE);
        g2.setFont(font(Font.BOLD, 16));
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString("TE", (40 - fm.stringWidth("TE")) / 2, (40 - fm.getHeight()) / 2 + fm.getAscent());
        g2.dispose();
    }
}
