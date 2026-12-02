package travelease;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import static travelease.Theme.*;

class HintField extends JTextField {
    private final String hint;
    private boolean focused;

    HintField(String hint, int columns) {
        super(columns);
        this.hint = hint;
        setOpaque(false);
        setFont(font(Font.PLAIN, 13));
        setForeground(TEXT);
        setCaretColor(ACCENT);
        setSelectionColor(new Color(190, 212, 244));
        setBorder(new EmptyBorder(8, 13, 8, 13));
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                focused = true;
                repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                focused = false;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D bg = (Graphics2D) g.create();
        bg.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth();
        int h = getHeight();
        bg.setColor(Color.WHITE);
        bg.fillRoundRect(0, 0, w - 1, h - 1, 10, 10);
        if (focused) {
            bg.setColor(new Color(30, 91, 168, 45));
            bg.setStroke(new BasicStroke(3f));
            bg.drawRoundRect(1, 1, w - 3, h - 3, 10, 10);
        }
        bg.setStroke(new BasicStroke(focused ? 1.5f : 1f));
        bg.setColor(focused ? ACCENT : INPUT_LINE);
        bg.drawRoundRect(0, 0, w - 1, h - 1, 10, 10);
        bg.dispose();

        super.paintComponent(g);

        if (getText().isEmpty() && !hint.isEmpty()) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setColor(new Color(150, 158, 172));
            g2.setFont(getFont());
            FontMetrics fm = g2.getFontMetrics();
            int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(hint, getInsets().left, y);
            g2.dispose();
        }
    }
}
