package model;

/** Kolač se prodaje na komad. Bezglutenska verzija je 10% skuplja. */
public class Kolac extends Poslastica {

    private static final double DOPLATA_BEZ_GLUTENA = 0.10;

    private boolean bezGlutena;

    public Kolac(String naziv, double cenaPoKomadu, int kolicinaNaStanju, boolean bezGlutena) {
        super(naziv, cenaPoKomadu, kolicinaNaStanju);
        this.bezGlutena = bezGlutena;
    }

    public boolean isBezGlutena() {
        return bezGlutena;
    }

    public void setBezGlutena(boolean bezGlutena) {
        this.bezGlutena = bezGlutena;
    }

    @Override
    public double izracunajCenu(int kolicina) {
        double cena = getOsnovnaCena() * kolicina;
        if (bezGlutena) {
            cena += cena * DOPLATA_BEZ_GLUTENA;
        }
        return cena;
    }

    @Override
    public String getTip() {
        return "Kolač";
    }

    @Override
    public String getOpis() {
        return super.getOpis() + (bezGlutena ? " (bez glutena)" : "");
    }
}
