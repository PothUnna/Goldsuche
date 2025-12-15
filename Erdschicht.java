/**
 * Eine Datenklasse, die eine Erdschicht beschreibt. Sie enthält Informationen
 * über die Sorte, die Dicke und den Goldanteil der Schicht. Die Klasse stellt
 * einfache Hilfsmethoden zur Verfügung, z. B. zum Auswaschen des Goldes oder
 * zum Abtragen eines Teils der Schicht.
 */
public class Erdschicht {
    private String sorte;
    private double dicke;
    private double goldanteil;

    public Erdschicht(String sorte, double dicke, double goldanteil) {
        this.sorte = sorte;
        this.dicke = dicke;
        this.goldanteil = goldanteil;
    }

    /**
     * Liefert die Sorte der Erdschicht.
     *
     * @return Sortenbezeichnung
     */
    public String gibSorte() {
        return sorte;
    }

    /**
     * Liefert die Dicke der Schicht.
     *
     * @return Dicke (z. B. in Metern)
     */
    public double gibDicke() {
        return dicke;
    }

    /**
     * Liefert den Goldanteil der Schicht (z. B. Anteil pro Volumeneinheit).
     *
     * @return Goldanteil
     */
    public double gibGoldanteil() {
        return goldanteil;
    }

    /**
     * Berechnet die geschätzte Goldmenge, die aus der kompletten Schicht
     * ausgewaschen werden kann (dicke * goldanteil).
     *
     * @return geschätzte Goldmenge
     */
    public double wwascheAus() {
        return dicke * goldanteil;
    }

    /**
     * Trägt `pDicke` von der Schicht ab und liefert eine neue
     * {@link Erdschicht}-Instanz mit der verbleibenden Dicke. Falls `pDicke`
     * größer oder gleich der aktuellen Dicke ist, wird eine Schicht mit
     * Dicke 0 zurückgegeben.
     *
     * @param pDicke abzutragende Dicke
     * @return neue {@link Erdschicht} mit verbleibender Dicke
     */
    public Erdschicht trageAb(double pDicke) {
        if (pDicke >= dicke) {
            return new Erdschicht(sorte, 0, goldanteil);
        } else {
            return new Erdschicht(sorte, dicke - pDicke, goldanteil);
        }
    }

    public String toString() {
        return "Erdschicht [sorte=" + sorte + ", dicke=" + dicke + ", goldanteil=" + goldanteil + "]";
    }
}