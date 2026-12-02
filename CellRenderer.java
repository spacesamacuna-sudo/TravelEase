package travelease;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import static travelease.Theme.*;

class CellRenderer extends DefaultTableCellRenderer {
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus,
                                                   int row, int column) {
        super.getTableCellRendererComponent(table, value, isSelected, false, row, column);
        int modelCol = table.convertColumnIndexToModel(column);

        if (modelCol == 7 && value instanceof Double) {
            setText(peso((Double) value));
        }
        setHorizontalAlignment(modelCol == 6 ? SwingConstants.CENTER
                : modelCol == 7 ? SwingConstants.RIGHT : SwingConstants.LEFT);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, ROW_LINE),
                new EmptyBorder(0, 8, 0, 8)));
        setFont(font(modelCol == 1 || modelCol == 7 ? Font.BOLD : Font.PLAIN, 13));
        Color zebra = row % 2 == 0 ? Color.WHITE : new Color(250, 251, 253);
        setBackground(isSelected ? SELECT_BG : zebra);
        setForeground(modelCol == 0 && !isSelected ? ACCENT : TEXT);
        return this;
    }
}
