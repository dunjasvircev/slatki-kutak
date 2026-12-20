package gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import model.Narudzbina;
import model.Poslasticarnica;

/** Tab sa istorijom narudžbina i ukupnim prometom. */
public class IstorijaPanel extends JPanel implements Osvezivo {

    private static final long serialVersionUID = 1L;

    private Poslasticarnica poslasticarnica;
    private JTextArea tekst = new JTextArea();
    private JLabel promet = new JLabel();

    public IstorijaPanel(Poslasticarnica poslasticarnica) {
        this.poslasticarnica = poslasticarnica;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        tekst.setEditable(false);
        tekst.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        tekst.setForeground(Tema.TEKST);
        tekst.setMargin(new Insets(10, 10, 10, 10));
        add(Tema.skrol(tekst), BorderLayout.CENTER);

        promet.setFont(Tema.TEKST_BOLD);
        promet.setForeground(Tema.TAMNO_ROZE);
        add(promet, BorderLayout.SOUTH);

        osvezi();
    }

    @Override
    public void osvezi() {
        StringBuilder sb = new StringBuilder();
        for (Narudzbina n : poslasticarnica.getNarudzbine()) {
            sb.append(n.napraviRacun()).append("\n\n");
        }
        if (sb.length() == 0) {
            sb.append("Još nema završenih narudžbina.");
        }
        tekst.setText(sb.toString());
        tekst.setCaretPosition(0);
        promet.setText(String.format("Ukupan promet: %.2f RSD   (broj narudžbina: %d)",
                poslasticarnica.getUkupanPromet(), poslasticarnica.getNarudzbine().size()));
    }
}
