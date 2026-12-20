package model;

import java.util.ArrayList;

/** Narudžbina jednog kupca; stavke čuva u ArrayList-i. Broj dobija tek kad se potvrdi. */
public class Narudzbina implements Naplativ {

    private int id = 0; // 0 = još nije potvrđena
    private Kupac kupac;
    private ArrayList<StavkaNarudzbine> stavke = new ArrayList<>();

    public Narudzbina(Kupac kupac) {
        if (kupac == null) {
            throw new IllegalArgumentException("Kupac ne sme biti null.");
        }
        this.kupac = kupac;
    }

    public int getId() {
        return id;
    }

    /** Poziva ga poslastičarnica kada se narudžbina završi. */
    public void potvrdi(int id) {
        if (this.id != 0) {
            throw new IllegalStateException("Narudžbina je već potvrđena.");
        }
        if (stavke.isEmpty()) {
            throw new IllegalStateException("Prazna narudžbina se ne može potvrditi.");
        }
        this.id = id;
    }

    public Kupac getKupac() {
        return kupac;
    }

    public ArrayList<StavkaNarudzbine> getStavke() {
        return new ArrayList<>(stavke);
    }

    /** Dodaje stavku i skida količinu sa stanja (baca izuzetak ako nema dovoljno). */
    public void dodajStavku(Poslastica poslastica, int kolicina) throws NedovoljnoNaStanjuException {
        StavkaNarudzbine stavka = new StavkaNarudzbine(poslastica, kolicina);
        poslastica.smanjiZalihe(kolicina);
        stavke.add(stavka);
    }

    public double getIznosBezPopusta() {
        double zbir = 0;
        for (StavkaNarudzbine s : stavke) {
            zbir += s.getUkupnaCena();
        }
        return zbir;
    }

    @Override
    public double getUkupnaCena() {
        return kupac.primeniPopust(getIznosBezPopusta());
    }

    @Override
    public String getOpis() {
        String broj = (id == 0) ? "(u izradi)" : "#" + id;
        return "Narudžbina " + broj + " - " + kupac.getIme();
    }

    public String napraviRacun() {
        StringBuilder sb = new StringBuilder();
        sb.append(getOpis()).append("\n");
        sb.append("--------------------------------------------\n");
        for (StavkaNarudzbine s : stavke) {
            sb.append(String.format("%s%n    = %.2f RSD%n", s.getOpis(), s.getUkupnaCena()));
        }
        sb.append("--------------------------------------------\n");
        sb.append(String.format("Iznos: %.2f RSD%n", getIznosBezPopusta()));
        sb.append(String.format("Popust (%s, %.0f%%): -%.2f RSD%n", kupac.getTipKupca(), kupac.getProcenatPopusta(),
                getIznosBezPopusta() - getUkupnaCena()));
        sb.append(String.format("UKUPNO: %.2f RSD%n", getUkupnaCena()));
        return sb.toString();
    }
}
