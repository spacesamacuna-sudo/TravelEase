package travelease;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import static travelease.Theme.*;

class HeaderRenderer extends DefaultTableCellRenderer {
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus,
                                                   int row, int column) {
        super.getTableCellRendererComponent(table, value, false, false, row, column);
        int modelCol = table.convertColumnIndexToModel(column);

        String arrow = "";
        RowSorter<?> sorter = table.getRowSorter();
        if (sorter != null && !sorter.getSortKeys().isEmpty()) {
            RowSorter.SortKey key = sorter.getSortKeys().get(0);
            if (key.getColumn() == modelCol) {
                arrow = key.getSortOrder() == SortOrder.ASCENDING ? "  ▲" : "  ▼";
            }
        }

        setText(String.valueOf(value) + arrow);
        setOpaque(true);
        setBackground(HEADER_BG);
        setForeground(new Color(51, 65, 85));
        setFont(font(Font.BOLD, 12));
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, LINE),
                new EmptyBorder(0, 8, 0, 8)));
        setHorizontalAlignment(modelCol == 6 ? SwingConstants.CENTER
                : modelCol == 7 ? SwingConstants.RIGHT : SwingConstants.LEFT);
        return this;
    }
}
