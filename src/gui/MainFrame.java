package gui;

import java.awt.BorderLayout;
import java.awt.Component;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;

import model.Poslasticarnica;

/** Glavni prozor aplikacije. */
public class MainFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    public MainFrame(Poslasticarnica poslasticarnica) {
        super(poslasticarnica.getNaziv());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 680);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Tema.POZADINA);
        setLayout(new BorderLayout());

        JLabel naslov = new JLabel("♥ " + poslasticarnica.getNaziv() + " ♥", SwingConstants.CENTER);
        naslov.setFont(Tema.NASLOV);
        naslov.setForeground(Tema.TAMNO_ROZE);
        JPanel gore = new JPanel(new BorderLayout());
        gore.setBackground(Tema.SVETLO_ROZE);
        gore.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        gore.add(naslov, BorderLayout.CENTER);
        add(gore, BorderLayout.NORTH);

        JTabbedPane tabovi = new JTabbedPane();
        tabovi.addTab("Ponuda", new PonudaPanel(poslasticarnica));
        tabovi.addTab("Kupci", new KupciPanel(poslasticarnica));
        tabovi.addTab("Nova narudžbina", new NarudzbinaPanel(poslasticarnica));
        tabovi.addTab("Istorija i promet", new IstorijaPanel(poslasticarnica));
        // pri svakoj promeni taba osveži prikaz tog panela
        tabovi.addChangeListener(e -> {
            Component c = tabovi.getSelectedComponent();
            if (c instanceof Osvezivo) {
                ((Osvezivo) c).osvezi();
            }
        });
        add(tabovi, BorderLayout.CENTER);
    }
}
