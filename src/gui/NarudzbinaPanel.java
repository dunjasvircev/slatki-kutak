package gui;

import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.SpinnerNumberModel;

import model.Kupac;
import model.NedovoljnoNaStanjuException;
import model.Narudzbina;
import model.Poslastica;
import model.Poslasticarnica;

/** Tab za pravljenje narudžbine: izaberi kupca, dodaj stavke u korpu, završi. */
public class NarudzbinaPanel extends JPanel implements Osvezivo {

    private static final long serialVersionUID = 1L;

    private Poslasticarnica poslasticarnica;
    private Narudzbina trenutna = null;

    private JComboBox<Kupac> kupacCombo = new JComboBox<>();
    private JComboBox<Poslastica> poslasticaCombo = new JComboBox<>();
    private JSpinner kolicina = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
    private JTextArea racun = new JTextArea();

    public NarudzbinaPanel(Poslasticarnica poslasticarnica) {
        this.poslasticarnica = poslasticarnica;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        poslasticaCombo.setRenderer(new DefaultListCellRenderer() {
            private static final long serialVersionUID = 1L;

            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Poslastica) {
                    Poslastica p = (Poslastica) value;
                    setText(p.getOpis() + "  [na stanju: " + p.getKolicinaNaStanju() + "]");
                }
                return this;
            }
        });

        kupacCombo.setRenderer(new DefaultListCellRenderer() {
            private static final long serialVersionUID = 1L;

            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Kupac) {
                    Kupac k = (Kupac) value;
                    setText(k.getIme() + " (" + k.getTipKupca() + ", popust " + (int) k.getProcenatPopusta() + "%)");
                }
                return this;
            }
        });
        
       
      
        JButton dodaj = Tema.dugme("Dodaj u korpu");
        JButton zavrsi = Tema.dugme("Završi narudžbinu");
        dodaj.addActionListener(e -> dodajUKorpu());
        zavrsi.addActionListener(e -> zavrsiNarudzbinu());

        JPanel red1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        red1.add(new JLabel("Kupac:"));
        red1.add(kupacCombo);

        JPanel red2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        red2.add(new JLabel("Poslastica:"));
        red2.add(poslasticaCombo);
        red2.add(new JLabel("Količina:"));
        red2.add(kolicina);
        red2.add(dodaj);

        JPanel gore = new JPanel(new GridLayout(2, 1));
        gore.add(red1);
        gore.add(red2);
        add(gore, BorderLayout.NORTH);

        racun.setEditable(false);
        racun.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        racun.setForeground(Tema.TEKST);
        racun.setMargin(new Insets(10, 10, 10, 10));
        add(Tema.skrol(racun), BorderLayout.CENTER);

        JPanel dole = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        dole.add(zavrsi);
        add(dole, BorderLayout.SOUTH);

        osvezi();
    }

    @Override
    public void osvezi() {
        int kupacIndeks = kupacCombo.getSelectedIndex();
        int poslasticaIndeks = poslasticaCombo.getSelectedIndex();

        kupacCombo.setModel(new DefaultComboBoxModel<>(poslasticarnica.getKupci().toArray(new Kupac[0])));
        poslasticaCombo.setModel(new DefaultComboBoxModel<>(poslasticarnica.getPonuda().toArray(new Poslastica[0])));

        if (kupacIndeks >= 0 && kupacIndeks < kupacCombo.getItemCount()) {
            kupacCombo.setSelectedIndex(kupacIndeks);
        }
        if (poslasticaIndeks >= 0 && poslasticaIndeks < poslasticaCombo.getItemCount()) {
            poslasticaCombo.setSelectedIndex(poslasticaIndeks);
        }
        // dok korpa nije prazna, kupac se ne menja
        kupacCombo.setEnabled(trenutna == null);
        prikaziKorpu();
    }

    private void dodajUKorpu() {
        Kupac kupac = (Kupac) kupacCombo.getSelectedItem();
        Poslastica poslastica = (Poslastica) poslasticaCombo.getSelectedItem();
        if (kupac == null || poslastica == null) {
            JOptionPane.showMessageDialog(this, "Izaberi kupca i poslasticu.", "Obaveštenje",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        Narudzbina n = (trenutna != null) ? trenutna : new Narudzbina(kupac);
        try {
            n.dodajStavku(poslastica, (Integer) kolicina.getValue());
            trenutna = n;
            kupacCombo.setEnabled(false);
        } catch (NedovoljnoNaStanjuException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Nema dovoljno", JOptionPane.WARNING_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
        }
        poslasticaCombo.repaint();
        prikaziKorpu();
    }

    private void zavrsiNarudzbinu() {
        if (trenutna == null) {
            JOptionPane.showMessageDialog(this, "Korpa je prazna.", "Obaveštenje", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        poslasticarnica.dodajNarudzbinu(trenutna);
        JOptionPane.showMessageDialog(this, "Narudžbina je završena!\n\n" + trenutna.napraviRacun(), "Račun",
                JOptionPane.INFORMATION_MESSAGE);
        trenutna = null;
        osvezi();
    }

    private void prikaziKorpu() {
        if (trenutna == null) {
            racun.setText("Korpa je prazna.\n\nIzaberi kupca i poslasticu, pa klikni \"Dodaj u korpu\".");
        } else {
            racun.setText(trenutna.napraviRacun());
        }
    }
}
