package gui;

import java.awt.Component;
import java.awt.GridLayout;

import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import model.Kolac;
import model.Poslastica;
import model.Sladoled;
import model.Torta;

/** Dijalog za unos nove poslastice (Kolač, Torta ili Sladoled). */
public class PoslasticaDijalog {

    private PoslasticaDijalog() {
    }

    /** Vraća novu poslasticu ili null ako je korisnik odustao. */
    public static Poslastica prikazi(Component roditelj) {
        JComboBox<String> vrsta = new JComboBox<>(new String[] { "Kolač", "Torta", "Sladoled" });
        JTextField naziv = new JTextField();
        JTextField cena = new JTextField();
        JTextField kolicina = new JTextField();
        JLabel l1 = new JLabel();
        JLabel l2 = new JLabel();
        JTextField tf1 = new JTextField();
        JTextField tf2 = new JTextField();
        JCheckBox bezGlutena = new JCheckBox("Bez glutena (+10%)");

        JLabel lCena = new JLabel("Cena (po komadu):");
        Runnable prilagodi = () -> {
            String v = (String) vrsta.getSelectedItem();
            boolean kolac = v.equals("Kolač");
            l1.setVisible(!kolac);
            tf1.setVisible(!kolac);
            l2.setVisible(!kolac);
            tf2.setVisible(!kolac);
            bezGlutena.setVisible(kolac);
            if (v.equals("Torta")) {
                lCena.setText("Cena (po kg):");
                l1.setText("Težina (kg):");
                l2.setText("Broj spratova (1-5):");
            } else if (v.equals("Sladoled")) {
                lCena.setText("Cena (po kugli):");
                l1.setText("Ukus:");
                l2.setText("Broj kugli (1-5):");
            } else {
                lCena.setText("Cena (po komadu):");
            }
        };
        vrsta.addActionListener(e -> prilagodi.run());
        prilagodi.run();

        JPanel forma = new JPanel(new GridLayout(0, 2, 8, 8));
        forma.add(new JLabel("Vrsta:"));
        forma.add(vrsta);
        forma.add(new JLabel("Naziv:"));
        forma.add(naziv);
        forma.add(lCena);
        forma.add(cena);
        forma.add(new JLabel("Količina na stanju:"));
        forma.add(kolicina);
        forma.add(l1);
        forma.add(tf1);
        forma.add(l2);
        forma.add(tf2);
        forma.add(new JLabel(""));
        forma.add(bezGlutena);

        while (true) {
            int odgovor = JOptionPane.showConfirmDialog(roditelj, forma, "Nova poslastica",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (odgovor != JOptionPane.OK_OPTION) {
                return null;
            }
            try {
                double c = Double.parseDouble(cena.getText().trim().replace(',', '.'));
                int k = Integer.parseInt(kolicina.getText().trim());
                String v = (String) vrsta.getSelectedItem();
                if (v.equals("Torta")) {
                    double kg = Double.parseDouble(tf1.getText().trim().replace(',', '.'));
                    int spratova = Integer.parseInt(tf2.getText().trim());
                    return new Torta(naziv.getText(), c, k, kg, spratova);
                } else if (v.equals("Sladoled")) {
                    int kugli = Integer.parseInt(tf2.getText().trim());
                    return new Sladoled(naziv.getText(), c, k, tf1.getText(), kugli);
                }
                return new Kolac(naziv.getText(), c, k, bezGlutena.isSelected());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(roditelj, "Unesi ispravne brojeve.", "Greška",
                        JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(roditelj, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
