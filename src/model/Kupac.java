package model;

/** Obican kupac - nema popust. Naslednici redefinisu getProcenatPopusta(). */
public class Kupac {

    private String ime;
    private String telefon;

    public Kupac(String ime, String telefon) {
        setIme(ime);
        setTelefon(telefon);
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        if (ime == null || ime.trim().isEmpty()) {
            throw new IllegalArgumentException("Ime ne sme biti prazno.");
        }
        this.ime = ime.trim();
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        if (telefon == null || !telefon.matches("[0-9+ /-]{6,15}")) {
            throw new IllegalArgumentException("Telefon nije ispravan (6-15 cifara).");
        }
        this.telefon = telefon;
    }

    public double getProcenatPopusta() {
        return 0;
    }

    public double primeniPopust(double iznos) {
        return iznos - iznos * getProcenatPopusta() / 100.0;
    }

    public String getTipKupca() {
        return "Običan kupac";
    }

    @Override
    public String toString() {
        return String.format("%s [%s] - %s (popust %.0f%%)", ime, telefon, getTipKupca(), getProcenatPopusta());
    }
}
