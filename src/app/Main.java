package app;

import javax.swing.SwingUtilities;

import gui.MainFrame;
import gui.Tema;
import model.Kolac;
import model.Kupac;
import model.Poslasticarnica;
import model.Sladoled;
import model.StudentskiKupac;
import model.Torta;
import model.VipKupac;

public class Main {

    public static void main(String[] args) {
        Poslasticarnica poslasticarnica = new Poslasticarnica("Slatki kutak");
        ubaciPocetnePodatke(poslasticarnica);

        SwingUtilities.invokeLater(() -> {
            Tema.primeni();
            new MainFrame(poslasticarnica).setVisible(true);
        });
    }

    private static void ubaciPocetnePodatke(Poslasticarnica p) {
        p.dodajPoslasticu(new Kolac("Baklava", 120, 30, false));
        p.dodajPoslasticu(new Kolac("Ladovo mleko", 140, 20, true));
        p.dodajPoslasticu(new Torta("Čokoladna torta", 2200, 5, 1.5, 2));
        p.dodajPoslasticu(new Torta("Voćna torta", 2000, 4, 2.0, 3));
        p.dodajPoslasticu(new Sladoled("Sladoled od vanile", 90, 50, "vanila", 2));
        p.dodajPoslasticu(new Sladoled("Sladoled od jagode", 90, 40, "jagoda", 3));

        p.dodajKupca(new Kupac("Marko Marković", "0641234567"));
        p.dodajKupca(new StudentskiKupac("Ana Anić", "0657654321"));
        p.dodajKupca(new VipKupac("Jelena Jović", "0601112223"));
    }
}
