package model;

/** Jedna stavka narudzbine: poslastica + kolicina. */
public class StavkaNarudzbine implements Naplativ {

    private Poslastica poslastica;
    private int kolicina;

    public StavkaNarudzbine(Poslastica poslastica, int kolicina) {
        if (poslastica == null) {
            throw new IllegalArgumentException("Poslastica ne sme biti null.");
        }
        if (kolicina <= 0) {
            throw new IllegalArgumentException("Količina mora biti veća od 0.");
        }
        this.poslastica = poslastica;
        this.kolicina = kolicina;
    }

    public Poslastica getPoslastica() {
        return poslastica;
    }

    public int getKolicina() {
        return kolicina;
    }

    @Override
    public double getUkupnaCena() {
        // polimorfizam: poziva se metoda Kolac/Torta/Sladoled, zavisno od stvarnog objekta
        return poslastica.izracunajCenu(kolicina);
    }

    @Override
    public String getOpis() {
        return kolicina + " x " + poslastica.getOpis();
    }
}
