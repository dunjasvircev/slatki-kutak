package model;

import java.util.ArrayList;

/** Glavna klasa koja drži ponudu, kupce i narudžbine. */
public class Poslasticarnica {

    private String naziv;
    private int brojacNarudzbina = 0;
    private ArrayList<Poslastica> ponuda = new ArrayList<>();
    private ArrayList<Kupac> kupci = new ArrayList<>();
    private ArrayList<Narudzbina> narudzbine = new ArrayList<>();

    public Poslasticarnica(String naziv) {
        if (naziv == null || naziv.trim().isEmpty()) {
            throw new IllegalArgumentException("Naziv poslastičarnice ne sme biti prazan.");
        }
        this.naziv = naziv.trim();
    }

    public String getNaziv() {
        return naziv;
    }

    public void dodajPoslasticu(Poslastica p) {
        if (p == null) {
            throw new IllegalArgumentException("Poslastica ne sme biti null.");
        }
        ponuda.add(p);
    }

    public void dodajKupca(Kupac k) {
        if (k == null) {
            throw new IllegalArgumentException("Kupac ne sme biti null.");
        }
        kupci.add(k);
    }

    /** Završava narudžbinu: dodeljuje joj broj i čuva je u istoriji. */
    public void dodajNarudzbinu(Narudzbina n) {
        if (n == null) {
            throw new IllegalArgumentException("Narudžbina ne sme biti null.");
        }
        n.potvrdi(++brojacNarudzbina);
        narudzbine.add(n);
    }

    public ArrayList<Poslastica> getPonuda() {
        return new ArrayList<>(ponuda);
    }

    public ArrayList<Kupac> getKupci() {
        return new ArrayList<>(kupci);
    }

    public ArrayList<Narudzbina> getNarudzbine() {
        return new ArrayList<>(narudzbine);
    }

    public double getUkupanPromet() {
        double zbir = 0;
        for (Narudzbina n : narudzbine) {
            zbir += n.getUkupnaCena();
        }
        return zbir;
    }
}
