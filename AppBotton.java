package travelease;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import static travelease.Theme.*;

class AppButton extends JButton {
    private final ButtonStyle style;

    AppButton(String text, ButtonStyle style) {
        super(text);
        this.style = style;
        setFont(font(Font.BOLD, 13));
        switch (style) {
            case PRIMARY:
                setForeground(Color.WHITE);
                break;
            case DANGER:
                setForeground(RED);
                break;
            case LIGHT:
                setForeground(ACCENT);
                break;
            default:
                setForeground(TEXT);
                break;
        }
        setContentAreaFilled(false);
        setOpaque(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setRolloverEnabled(true);
        setBorder(new EmptyBorder(10, 20, 10, 20));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    AppButton compact() {
        setFont(font(Font.BOLD, 12));
        setBorder(new EmptyBorder(6, 14, 6, 14));
        return this;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        boolean hover = getModel().isRollover();
        boolean pressed = getModel().isPressed();
        int w = getWidth() - 1;
        int h = getHeight() - 1;

        Paint fill;
        Color outline = null;
        switch (style) {
            case PRIMARY:
                Color base = pressed ? shade(ACCENT, -30) : hover ? shade(ACCENT, -14) : ACCENT;
                fill = new GradientPaint(0, 0, shade(base, 16), 0, h, shade(base, -8));
                break;
            case DANGER:
                fill = pressed ? new Color(246, 205, 205) : hover ? RED_SOFT : Color.WHITE;
                outline = RED;
                break;
            case LIGHT:
                fill = pressed ? new Color(222, 232, 247) : hover ? new Color(238, 244, 252) : Color.WHITE;
                break;
            default:
                fill = pressed ? new Color(228, 233, 241) : hover ? new Color(244, 246, 250) : Color.WHITE;
                outline = hover ? ACCENT : INPUT_LINE;
                break;
        }
        g2.setPaint(fill);
        g2.fillRoundRect(0, 0, w, h, 10, 10);
        if (outline != null) {
            g2.setColor(outline);
            g2.drawRoundRect(0, 0, w, h, 10, 10);
        }
        g2.dispose();
        super.paintComponent(g);
    }
}
