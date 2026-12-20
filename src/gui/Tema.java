package gui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.UIManager;

/** Roze "girlypop" izgled cele aplikacije na jednom mestu. */
public final class Tema {

    public static final Color POZADINA = new Color(0xFFF0F6);
    public static final Color SVETLO_ROZE = new Color(0xFFD6E7);
    public static final Color ROZE = new Color(0xFF7FAE);
    public static final Color TAMNO_ROZE = new Color(0xD6336C);
    public static final Color TEKST = new Color(0x5A2A3F);

    public static final Font NASLOV = new Font("Segoe Script", Font.BOLD, 32);
    public static final Font TEKST_FONT = new Font("Georgia", Font.PLAIN, 14);
    public static final Font TEKST_BOLD = new Font("Georgia", Font.BOLD, 14);

    private Tema() {
    }

    public static void primeni() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            // ostaje podrazumevani izgled
        }
        UIManager.put("Panel.background", POZADINA);
        UIManager.put("OptionPane.background", POZADINA);
        UIManager.put("OptionPane.messageForeground", TEKST);
        UIManager.put("Label.foreground", TEKST);
        UIManager.put("Label.font", TEKST_FONT);
        UIManager.put("CheckBox.background", POZADINA);
        UIManager.put("CheckBox.foreground", TEKST);
        UIManager.put("CheckBox.font", TEKST_FONT);
        UIManager.put("TextField.font", TEKST_FONT);
        UIManager.put("ComboBox.font", TEKST_FONT);
        UIManager.put("Spinner.font", TEKST_FONT);
        UIManager.put("TabbedPane.font", TEKST_BOLD);
        UIManager.put("TabbedPane.selected", SVETLO_ROZE);
        UIManager.put("TabbedPane.background", POZADINA);
        UIManager.put("TabbedPane.contentAreaColor", POZADINA);
        UIManager.put("TabbedPane.focus", POZADINA);
        UIManager.put("TabbedPane.light", ROZE);
        UIManager.put("TabbedPane.highlight", ROZE);
        UIManager.put("TabbedPane.shadow", ROZE);
        UIManager.put("TabbedPane.darkShadow", ROZE);
        UIManager.put("Button.select", TAMNO_ROZE);
    }

    public static JButton dugme(String tekst) {
        JButton b = new JButton(tekst);
        b.setBackground(ROZE);
        b.setForeground(Color.WHITE);
        b.setFont(TEKST_BOLD);
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static void stilizuj(JTable t) {
        t.setFont(TEKST_FONT);
        t.setForeground(TEKST);
        t.setBackground(Color.WHITE);
        t.setRowHeight(28);
        t.setGridColor(SVETLO_ROZE);
        t.setSelectionBackground(ROZE);
        t.setSelectionForeground(Color.WHITE);
        t.getTableHeader().setFont(TEKST_BOLD);
        t.getTableHeader().setBackground(ROZE);
        t.getTableHeader().setForeground(Color.WHITE);
        t.getTableHeader().setReorderingAllowed(false);
    }

    public static JScrollPane skrol(java.awt.Component c) {
        JScrollPane sp = new JScrollPane(c);
        sp.getViewport().setBackground(Color.WHITE);
        sp.setBorder(BorderFactory.createLineBorder(ROZE, 2));
        return sp;
    }
}
