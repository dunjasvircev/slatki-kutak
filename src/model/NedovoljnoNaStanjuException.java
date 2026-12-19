package model;

/**
 * Izuzetak koji se baca kada se trazi vise proizvoda nego sto ima na stanju.
 */
public class NedovoljnoNaStanjuException extends Exception {

    private static final long serialVersionUID = 1L;

    public NedovoljnoNaStanjuException(String naziv, int naStanju, int traženo) {
        super("Nedovoljno na stanju za '" + naziv + "': traženo " + traženo + ", na stanju " + naStanju + ".");
    }
}
