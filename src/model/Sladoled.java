package model;

/** Sladoled se prodaje u porcijama, a cena zavisi od broja kugli u porciji. */
public class Sladoled extends Poslastica {

    private String ukus;
    private int brojKugli;

    public Sladoled(String naziv, double cenaPoKugli, int kolicinaNaStanju, String ukus, int brojKugli) {
        super(naziv, cenaPoKugli, kolicinaNaStanju);
        setUkus(ukus);
        setBrojKugli(brojKugli);
    }

    public String getUkus() {
        return ukus;
    }

    public void setUkus(String ukus) {
        if (ukus == null || ukus.trim().isEmpty()) {
            throw new IllegalArgumentException("Ukus ne sme biti prazan.");
        }
        this.ukus = ukus.trim();
    }

    public int getBrojKugli() {
        return brojKugli;
    }

    public void setBrojKugli(int brojKugli) {
        if (brojKugli < 1 || brojKugli > 5) {
            throw new IllegalArgumentException("Broj kugli mora biti između 1 i 5.");
        }
        this.brojKugli = brojKugli;
    }

    @Override
    public double izracunajCenu(int kolicina) {
        return getOsnovnaCena() * brojKugli * kolicina;
    }

    @Override
    public String getTip() {
        return "Sladoled";
    }

    @Override
    public String getOpis() {
        return super.getOpis() + " (ukus: " + ukus + ", kugli: " + brojKugli + ")";
    }
}
