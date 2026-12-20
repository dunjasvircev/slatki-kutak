package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import model.Poslastica;
import model.Poslasticarnica;

/** Tab sa ponudom: tabela poslastica, dodavanje nove i dopuna zaliha. */
public class PonudaPanel extends JPanel implements Osvezivo {

    private static final long serialVersionUID = 1L;

    private Poslasticarnica poslasticarnica;
    private DefaultTableModel model = new DefaultTableModel(
            new String[] { "Opis", "Osnovna cena (RSD)", "Na stanju" }, 0) {
        private static final long serialVersionUID = 1L;

        @Override
        public boolean isCellEditable(int red, int kolona) {
            return false;
        }
    };
    private JTable tabela = new JTable(model);

    public PonudaPanel(Poslasticarnica poslasticarnica) {
        this.poslasticarnica = poslasticarnica;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        Tema.stilizuj(tabela);
        tabela.getColumnModel().getColumn(0).setPreferredWidth(500);
        add(Tema.skrol(tabela), BorderLayout.CENTER);

        JButton dodaj = Tema.dugme("Dodaj poslasticu");
        JButton dopuni = Tema.dugme("Dopuni zalihe");
        dodaj.addActionListener(e -> dodajPoslasticu());
        dopuni.addActionListener(e -> dopuniZalihe());

        JPanel dugmad = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        dugmad.add(dodaj);
        dugmad.add(dopuni);
        add(dugmad, BorderLayout.SOUTH);

        osvezi();
    }

    @Override
    public void osvezi() {
        model.setRowCount(0);
        for (Poslastica p : poslasticarnica.getPonuda()) {
            model.addRow(new Object[] { p.getOpis(), String.format("%.2f", p.getOsnovnaCena()),
                    p.getKolicinaNaStanju() });
        }
    }

    private void dodajPoslasticu() {
        Poslastica nova = PoslasticaDijalog.prikazi(this);
        if (nova != null) {
            poslasticarnica.dodajPoslasticu(nova);
            osvezi();
        }
    }

    private void dopuniZalihe() {
        int red = tabela.getSelectedRow();
        if (red < 0) {
            JOptionPane.showMessageDialog(this, "Prvo izaberi poslasticu u tabeli.", "Obaveštenje",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String unos = JOptionPane.showInputDialog(this, "Koliko komada dodati na stanje?");
        if (unos == null) {
            return;
        }
        try {
            int kolicina = Integer.parseInt(unos.trim());
            poslasticarnica.getPonuda().get(red).povecajZalihe(kolicina);
            osvezi();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Unesi ceo broj.", "Greška", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }
}
