package model;

/** Student ima popust od 10%. */
public class StudentskiKupac extends Kupac {

    public StudentskiKupac(String ime, String telefon) {
        super(ime, telefon);
    }

    @Override
    public double getProcenatPopusta() {
        return 10;
    }

    @Override
    public String getTipKupca() {
        return "Student";
    }
}
