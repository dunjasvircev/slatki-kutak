package model;

/** VIP kupac ima popust od 20%. */
public class VipKupac extends Kupac {

    public VipKupac(String ime, String telefon) {
        super(ime, telefon);
    }

    @Override
    public double getProcenatPopusta() {
        return 20;
    }

    @Override
    public String getTipKupca() {
        return "VIP kupac";
    }
}
