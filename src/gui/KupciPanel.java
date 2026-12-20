package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import model.Kupac;
import model.Poslasticarnica;
import model.StudentskiKupac;
import model.VipKupac;

/** Tab sa kupcima: tabela i forma za registraciju novog kupca. */
public class KupciPanel extends JPanel implements Osvezivo {

    private static final long serialVersionUID = 1L;

    private Poslasticarnica poslasticarnica;
    private DefaultTableModel model = new DefaultTableModel(
            new String[] { "Ime i prezime", "Telefon", "Vrsta kupca", "Popust" }, 0) {
        private static final long serialVersionUID = 1L;

        @Override
        public boolean isCellEditable(int red, int kolona) {
            return false;
        }
    };
    private JTable tabela = new JTable(model);
    private JTextField ime = new JTextField(14);
    private JTextField telefon = new JTextField(10);
    private JComboBox<String> vrsta = new JComboBox<>(new String[] { "Običan", "Student", "VIP" });

    public KupciPanel(Poslasticarnica poslasticarnica) {
        this.poslasticarnica = poslasticarnica;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        Tema.stilizuj(tabela);
        add(Tema.skrol(tabela), BorderLayout.CENTER);

        JButton dodaj = Tema.dugme("Registruj kupca");
        dodaj.addActionListener(e -> registruj());

        JPanel forma = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        forma.add(new JLabel("Ime:"));
        forma.add(ime);
        forma.add(new JLabel("Telefon:"));
        forma.add(telefon);
        forma.add(vrsta);
        forma.add(dodaj);
        add(forma, BorderLayout.SOUTH);

        osvezi();
    }

    @Override
    public void osvezi() {
        model.setRowCount(0);
        for (Kupac k : poslasticarnica.getKupci()) {
            model.addRow(new Object[] { k.getIme(), k.getTelefon(), k.getTipKupca(),
                    String.format("%.0f%%", k.getProcenatPopusta()) });
        }
    }

    private void registruj() {
        try {
            String izbor = (String) vrsta.getSelectedItem();
            Kupac k;
            if (izbor.equals("Student")) {
                k = new StudentskiKupac(ime.getText(), telefon.getText());
            } else if (izbor.equals("VIP")) {
                k = new VipKupac(ime.getText(), telefon.getText());
            } else {
                k = new Kupac(ime.getText(), telefon.getText());
            }
            poslasticarnica.dodajKupca(k);
            ime.setText("");
            telefon.setText("");
            osvezi();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }
}
