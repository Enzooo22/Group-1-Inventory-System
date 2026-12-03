
package com.mycompany.inventorysystem;


import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicButtonUI;


 
public final class Theme {

    private Theme() {}

    
    public static final Color BG = new Color(218, 222, 228);
    public static final Color PANEL = new Color(198, 204, 212);

    
    public static final Color DARK_RED = new Color(122, 22, 34);

    
    public static final Color ADD_BLUE = new Color(21, 101, 192);
    public static final Color UPDATE_GREEN = new Color(34, 118, 56);
    public static final Color DELETE_RED = new Color(198, 40, 40);

    public static void addButton(JButton b)    { style(b, ADD_BLUE); }
    public static void updateButton(JButton b) { style(b, UPDATE_GREEN); }
    public static void deleteButton(JButton b) { style(b, DELETE_RED); }
    public static void themeButton(JButton b)  { style(b, DARK_RED); }

    public static void styleTable(JTable table) {
        table.setBackground(Color.WHITE);
        table.setForeground(new Color(28, 32, 38));
        table.setFillsViewportHeight(true);
        table.setRowHeight(26);
        table.setGridColor(new Color(210, 215, 222));
        table.getTableHeader().setBackground(DARK_RED);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(table.getTableHeader().getFont().deriveFont(Font.BOLD));
    }

    private static void style(final JButton b, final Color base) {
      
        b.setUI(new BasicButtonUI());
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setForeground(Color.WHITE);
        b.setFont(b.getFont().deriveFont(Font.BOLD));
        b.setBorder(new EmptyBorder(6, 12, 6, 12));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBackground(base);

     
        b.getModel().addChangeListener(e -> {
            if (!b.isEnabled()) {
                b.setBackground(new Color(170, 170, 170));
            } else if (b.getModel().isPressed()) {
                b.setBackground(base.darker());
            } else if (b.getModel().isRollover()) {
                b.setBackground(base.brighter());
            } else {
                b.setBackground(base);
            }
        });
    }
}
