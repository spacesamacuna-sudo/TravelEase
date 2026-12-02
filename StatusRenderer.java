package travelease;

import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import static travelease.Theme.*;

class StatusRenderer implements TableCellRenderer {
    private final JPanel panel = new JPanel(new GridBagLayout());
    private final Pill pill = new Pill("", AMBER_SOFT, AMBER);

    StatusRenderer() {
        panel.add(pill);
        panel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, ROW_LINE));
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus,
                                                   int row, int column) {
        String status = String.valueOf(value);
        pill.setText(status);
        pill.setColors(statusBackground(status), statusForeground(status));
        Color zebra = row % 2 == 0 ? Color.WHITE : new Color(250, 251, 253);
        panel.setBackground(isSelected ? SELECT_BG : zebra);
        return panel;
    }
}
