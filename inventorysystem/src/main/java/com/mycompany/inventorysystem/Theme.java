/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.inventorysystem;


import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicButtonUI;

/**
 * Shared colors and button styling so every screen looks the same.
 * Add = blue, Update = green, Delete = red, everything else = dark red.
 *
 * @author emboy
 */
public final class Theme {

    private Theme() {}

    
    public static final Color BG = new Color(236, 236, 238);
    public static final Color PANEL = new Color(222, 222, 226);

    
    public static final Color DARK_RED = new Color(128, 24, 32);

    
    public static final Color ADD_BLUE = new Color(25, 118, 210);
    public static final Color UPDATE_GREEN = new Color(46, 125, 50);
    public static final Color DELETE_RED = new Color(211, 47, 47);

    public static void addButton(JButton b)    { style(b, ADD_BLUE); }
    public static void updateButton(JButton b) { style(b, UPDATE_GREEN); }
    public static void deleteButton(JButton b) { style(b, DELETE_RED); }
    public static void themeButton(JButton b)  { style(b, DARK_RED); }

    public static void styleTable(JTable table) {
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
