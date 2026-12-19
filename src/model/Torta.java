package model;

/** Torta se prodaje po kilogramu, a svaki sprat preko prvog se doplacuje. */
public class Torta extends Poslastica {

    private static final double DOPLATA_PO_SPRATU = 300.0;

    private double tezinaKg;
    private int brojSpratova;

    public Torta(String naziv, double cenaPoKg, int kolicinaNaStanju, double tezinaKg, int brojSpratova) {
        super(naziv, cenaPoKg, kolicinaNaStanju);
        setTezinaKg(tezinaKg);
        setBrojSpratova(brojSpratova);
    }

    public double getTezinaKg() {
        return tezinaKg;
    }

    public void setTezinaKg(double tezinaKg) {
        if (tezinaKg <= 0) {
            throw new IllegalArgumentException("Težina torte mora biti veća od 0.");
        }
        this.tezinaKg = tezinaKg;
    }

    public int getBrojSpratova() {
        return brojSpratova;
    }

    public void setBrojSpratova(int brojSpratova) {
        if (brojSpratova < 1 || brojSpratova > 5) {
            throw new IllegalArgumentException("Broj spratova mora biti između 1 i 5.");
        }
        this.brojSpratova = brojSpratova;
    }

    @Override
    public double izracunajCenu(int kolicina) {
        double jednaTorta = getOsnovnaCena() * tezinaKg + DOPLATA_PO_SPRATU * (brojSpratova - 1);
        return jednaTorta * kolicina;
    }

    @Override
    public String getTip() {
        return "Torta";
    }

    @Override
    public String getOpis() {
        return super.getOpis() + " (" + tezinaKg + " kg, spratova: " + brojSpratova + ")";
    }
}
