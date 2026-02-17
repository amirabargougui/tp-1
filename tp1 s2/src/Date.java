public class Date {

    private int jour;
    private int mois;
    private int annee;

    // Constructeur avec throws
    public Date(int j, int m, int a)
            throws NombreJourException, NumeroMoisException {

        if (j < 1 || j > 31) {
            throw new NombreJourException("Jour invalide (1-31 seulement)");
        }

        if (m < 1 || m > 12) {
            throw new NumeroMoisException("Mois invalide (1-12 seulement)");
        }

        this.jour = j;
        this.mois = m;
        this.annee = a;
    }

    public String affichage() {
        return jour + "/" + mois + "/" + annee;
    }
}
