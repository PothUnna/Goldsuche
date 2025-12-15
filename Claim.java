/**
 * Verwaltung einer Fläche (Claim) aus mehreren Parzellen in einem
 * zweidimensionalen Array. Bietet Zugriff auf einzelne Parzellen und eine
 * Stabilitätsprüfung, die auf Differenzen der aktuellen Abbautiefen
 * benachbarter Parzellen basiert.
 */
public class Claim {

    private Parzelle[][] grid;
    private int rows;
    private int cols;

    /**
     * Erzeugt einen Claim aus dem übergebenen 2D-Array von Parzellen. Falls
     * `pGrid` null ist, wird ein leeres Array verwendet.
     *
     * @param pGrid 2D-Array mit Parzellen (Zeilen x Spalten)
     */
    public Claim(Parzelle[][] pGrid) {
        if (pGrid == null) {
            this.grid = new Parzelle[0][0];
            this.rows = 0;
            this.cols = 0;
        } else {
            this.grid = pGrid;
            this.rows = pGrid.length;
            this.cols = (this.rows > 0 && pGrid[0] != null) ? pGrid[0].length : 0;
        }
    }

    /**
     * Liefert die Parzelle an der angegebenen Position oder `null`, falls die
     * Koordinaten außerhalb des Bereichs liegen.
     *
     * @param pZeile  Index der Zeile (0-basiert)
     * @param pSpalte Index der Spalte (0-basiert)
     * @return Parzelle oder null
     */
    public Parzelle gibParzelle(int pZeile, int pSpalte) {
        if (pZeile < 0 || pZeile >= rows || pSpalte < 0 || pSpalte >= cols) {
            return null;
        }
        return grid[pZeile][pSpalte];
    }

    /**
     * Prüft, ob der Claim stabil ist. Zwei benachbarte Parzellen gelten als
     * instabil, falls die Differenz ihrer aktuellen Abbautiefen größer als
     * `pMax` ist. Es wird nur in Rechts- und Unterrichtung verglichen, um
     * alle benachbarten Paare einmal zu prüfen.
     *
     * @param pMax maximale erlaubte Tiefendifferenz
     * @return true, falls alle benachbarten Differenzen ≤ pMax sind
     */
    public boolean istStabil(double pMax) {
        if (pMax < 0) {
            return false;
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                Parzelle current = grid[i][j];
                // rechts vergleichen
                if (j + 1 < cols) {
                    if (berechneTiefendifferenz(current, grid[i][j + 1]) > pMax) {
                        return false;
                    }
                }
                // unten vergleichen
                if (i + 1 < rows) {
                    if (berechneTiefendifferenz(current, grid[i + 1][j]) > pMax) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /**
     * Berechnet die absolute Differenz der aktuellen Abbautiefen zweier
     * Parzellen. Null-Parzellen werden als Tiefe 0.0 betrachtet.
     *
     * @param pParzelle1 erste Parzelle
     * @param pParzelle2 zweite Parzelle
     * @return absolute Differenz der Abbautiefen
     */
    private double berechneTiefendifferenz(Parzelle pParzelle1, Parzelle pParzelle2) {
        double d1 = (pParzelle1 == null) ? 0.0 : pParzelle1.gibtAktuelleAbbautiefe();
        double d2 = (pParzelle2 == null) ? 0.0 : pParzelle2.gibtAktuelleAbbautiefe();
        return Math.abs(d1 - d2);
    }

}
